package com.hage.aoc.day7;

import com.hage.aoc.module.FileModule;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.microsoft.z3.*;

public class Day7 {

    final String filepath = getClass().getClassLoader().getResource("day7.txt").getPath();

    private final String SHOVEL = "SHOVEL";
    private final String BIGX = "X";

    private final String x = "x";
    private final String y = "y";;

    HashMap<String, Point> coordinateMap = new HashMap<>();

    private void setPoint(String id, String coordinates) {

        String[] coordinatesArray = coordinates.split(",");

        coordinateMap.put(id, new Point(
                Integer.parseInt(coordinatesArray[0]),
                Integer.parseInt(coordinatesArray[1])
            )
        );

    }

    private boolean fromPoint(String id, String fromId, Point movementCoordinates) {

        if (!coordinateMap.containsKey(fromId)) {
            return false;
        }

        Point fromPoint = coordinateMap.get(fromId);
        Point movementPoint = new Point(
                fromPoint.x + movementCoordinates.x,
                fromPoint.y + movementCoordinates.y
        );

        coordinateMap.put(id, movementPoint);

        return true;
    }

    private boolean betweenPoints(String id, String idA, String idB) {

        if (!coordinateMap.containsKey(idA) || !coordinateMap.containsKey(idB)) {
            return false;
        }

        Point pointA =  coordinateMap.get(idA);
        Point pointB =  coordinateMap.get(idB);

        Point movementPoint = new Point(
                (pointA.x + pointB.x) / 2,
                (pointA.y + pointB.y) / 2
        );

        coordinateMap.put(id, movementPoint);

        return true;

    }

//    Find idB
    private boolean findFromMiddle(String idM, String idA, String idB) {

        if (!coordinateMap.containsKey(idA) || !coordinateMap.containsKey(idM)) {
            return false;
        }

        Point pointA =  coordinateMap.get(idA);
        Point pointM =  coordinateMap.get(idM);

        int dx =  pointM.x - pointA.x;
        int dy =  pointM.y - pointA.y;

        Point movementPoint = new Point(
                pointM.x + dx,
                pointM.y + dy
        );

        coordinateMap.put(idB, movementPoint);

        return true;

    }

    private boolean interpreter(String line) {

        String[] parts = line.split(" ");

//        Sample line: A is at 10606,13707
        if( line.contains("at") ) {

            setPoint(
                    parts[0],
                    parts[3]
            );

//        Sample line: B is +17,-161 from A
        } else if( line.contains("from") ) {

            String[] coordinatesArray = parts[2].split(",");

            Point movementPoint = new Point(
                    Integer.parseInt(coordinatesArray[0]),
                    Integer.parseInt(coordinatesArray[1])
            );

            boolean check = fromPoint(
                    parts[0],
                    parts[4],
                    movementPoint
            );

            if(check) {
               return true;
            }

            movementPoint.x *= -1;
            movementPoint.y *= -1;

            return fromPoint(
                    parts[4],
                    parts[0],
                    movementPoint
            );

//        Sample line: SHOVEL is between F and C
        } else if( line.contains("between") ) {

            boolean check = betweenPoints(
                    parts[0],
                    parts[3],
                    parts[5]
            );

            if(check) {
                return true;
            }

            check = findFromMiddle(
                    parts[0],
                    parts[3],
                    parts[5]
            );

            if(check) {
                return true;
            }

            return findFromMiddle(
                    parts[0],
                    parts[5],
                    parts[3]
            );

        } else {
            return false;
        }

        return true;
    }

    private void z3Solver(List<String> lines) {

        try(Context ctx = new Context()) {

//            Step 1: Declare Variables
            Map<String, IntExpr> variables = declareVariables(ctx, lines);

//            Step 2: Build the solver and add constraints
            Solver solver = createSolver(ctx, lines, variables);

            Status status = solver.check();

            System.out.println(status);

            if (status == Status.SATISFIABLE) {
                Model model = solver.getModel();

                System.out.printf(
                        "X Coordinates (%s,%s)\n",
                        model.eval( variables.get(BIGX + x), true ),
                        model.eval( variables.get(BIGX + y), true )
                );

                int coordX = Integer.parseInt(model.eval( variables.get(BIGX + x), true ).toString());
                int coordY = Integer.parseInt(model.eval( variables.get(BIGX + y), true ).toString());

                coordinateMap.put(BIGX, new Point(coordX, coordY));

            }
        }

    }

    private IntExpr resolveExpression(Map<String, IntExpr> variables, Context ctx, String variableName, String dimension) {

        if(variables.containsKey(variableName + dimension)) {
            return variables.get(variableName + dimension);
        }

        return dimension.equals(x) ? ctx.mkInt(coordinateMap.get(variableName).x) :
                                        ctx.mkInt(coordinateMap.get(variableName).y);

    }

    private Solver createSolver(Context ctx, List<String> lines,  Map<String, IntExpr> variables) {

        Solver solver = ctx.mkSolver();

        for (String line : lines) {

            String[] parts = line.split(" ");

//            Sample Line: CBC(a) is +260,+145(c) from TQRJ(b)
            if( line.contains("from") ) {

                String a = parts[0]; // CBC
                String b = parts[4]; // TQRJ

                String[] coordinatesArray = parts[2].split(",");

//                CBC
                IntExpr ax = resolveExpression(variables, ctx, a, x);
                IntExpr ay = resolveExpression(variables, ctx, a, y);

//                TQRJ
                IntExpr bx = resolveExpression(variables, ctx, b, x);
                IntExpr by = resolveExpression(variables, ctx, b, y);

//                +260,+145
                IntExpr cx = ctx.mkInt( Integer.parseInt(coordinatesArray[0]) );
                IntExpr cy = ctx.mkInt( Integer.parseInt(coordinatesArray[1]) );

//                X coordinates
//                bx + cx = ax
                solver.add(
                        ctx.mkEq( ctx.mkAdd(bx, cx), ax)
                );

//                Y coordinates
//                by + cy = ay
                solver.add(
                        ctx.mkEq( ctx.mkAdd(by, cy), ay)
                );

//                GNW(a) is between NFWHMK(b) and QKDTD(c)
            } else if(  line.contains("between") ) {

                String a = parts[0];
                String b = parts[3];
                String c = parts[5];

//                GNW
                IntExpr ax = resolveExpression(variables, ctx, a, x);
                IntExpr ay = resolveExpression(variables, ctx, a, y);

//                NFWHMK
                IntExpr bx = resolveExpression(variables, ctx, b, x);
                IntExpr by = resolveExpression(variables, ctx, b, y);

//                QKDTD
                IntExpr cx = resolveExpression(variables, ctx, c, x);
                IntExpr cy = resolveExpression(variables, ctx, c, y);


//                X coordinates
//                (bx + cx) / 2 = 2 * ax
//                bx + cx = 2 * ax
                solver.add(
                        ctx.mkEq( ctx.mkAdd(bx, cx), ctx.mkMul(ctx.mkInt(2), ax))
                );

//                Y coordinates
//                (by + cy) / 2 = 2 * ay
//                by + cy = 2 * ay
                solver.add(
                        ctx.mkEq( ctx.mkAdd(by, cy), ctx.mkMul(ctx.mkInt(2), ay))
                );
            }

        }

        return solver;
    }

    private Map<String, IntExpr> declareVariables(Context ctx, List<String> lines) {

        Map<String, IntExpr> variables = new HashMap<>();

        for(String line : lines) {

            for(String s : line.split(" ")) {

                switch (s) {
                    case "is", "at", "between", "from":
                        break;
                    default:

                        if( !coordinateMap.containsKey(s) ) {
//                            create variables for x and y values of the unknown s
                            variables.put(s + x, ctx.mkIntConst( s + x ) );
                            variables.put(s + y, ctx.mkIntConst( s + y ) );
                        }

                }

            }

        }

        return variables;
    }

    public void solve(List<String> input) {

        List<String> skippedLines = new ArrayList<>();

        loop: while(!input.isEmpty() && (!coordinateMap.containsKey(SHOVEL) || !coordinateMap.containsKey(BIGX)) ) {

            for(String line: input) {

                if(!interpreter(line)) {
                    skippedLines.add(line);
                }

            }

            if(input.size() == skippedLines.size()) {
                break loop;
            }

            input = skippedLines;
            skippedLines = new ArrayList<>();

        }

//        Z3 Solver
        z3Solver(input);

        Point shovelCoordinates = coordinateMap.get(SHOVEL);
        Point bigXCoordinates = coordinateMap.get(BIGX);

        System.out.printf("Part 1: Shovel coordinates: %d,%d\n", shovelCoordinates.x, shovelCoordinates.y);

        System.out.printf("Part 2: X coordinates: %d,%d\n", bigXCoordinates.x, bigXCoordinates.y);

    }

    public void day7() {

        long startTime = System.currentTimeMillis();

        List<String> input = FileModule.readFile(filepath);

        solve(input);

        long endTime = System.currentTimeMillis();

        System.out.printf("Day 7 - Total Execution Time: %dms\n", (endTime - startTime));

    }

}
