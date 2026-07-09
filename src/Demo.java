public class Demo {
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("   EXAMPLE 1: Small Instance (3 Items)           ");
        System.out.println("=================================================");
        //  (id, profit, weight, volume)
        Item[] items1 = {
                new Item(1, 40, 2, 3),
                new Item(2, 50, 3, 1),
                new Item(3, 30, 1, 2)
        };
        int maxW1 = 4;
        int maxV1 = 4;

        runSolvers(items1, maxW1, maxV1);

        System.out.println("\n=================================================");
        System.out.println("   EXAMPLE 2: Edge Case Instance (4 Items)       ");
        System.out.println("=================================================");
        Item[] items2 = {
                new Item(1, 10, 5, 5),
                new Item(2, 20, 1, 1),
                new Item(3, 15, 2, 2),
                new Item(4, 25, 3, 3)
        };
        int maxW2 = 5;
        int maxV2 = 5;

        runSolvers(items2, maxW2, maxV2);
        System.out.println("\n=================================================");
        System.out.println("   EXAMPLE 3: Greedy Counter-Example (Suboptimal)");
        System.out.println("=================================================");
        Item[] items3 = {
                new Item(1, 66, 3, 3),
                new Item(2, 40, 2, 2),
                new Item(3, 40, 2, 2)
        };
        int maxW3 = 4;
        int maxV3 = 4;

        runSolvers(items3, maxW3, maxV3);
    }

    private static void runSolvers(Item[] items, int maxW, int maxV) {
        int profitDP = new DPSolver().solve(items.clone(), maxW, maxV);
        int profitBT = new BacktrackingSolver().solve(items.clone(), maxW, maxV);
        int profitBNB = new SimpleBranchAndBound().solve(items.clone(), maxW, maxV);
        int profitGreedy = new GreedySolver().solve(items.clone(), maxW, maxV); // کلاس جدید

        System.out.println(" -> Dynamic Programming Optimal Profit: " + profitDP);
        System.out.println(" -> Backtracking Optimal Profit:        " + profitBT);
        System.out.println(" -> Branch and Bound Optimal Profit:    " + profitBNB);
        System.out.println(" -> Greedy (Approx..) Profit:      " + profitGreedy);

        if (profitDP == profitBT && profitBT == profitBNB) {
            System.out.print("Result: All optimal solvers matched!");
            if (profitGreedy < profitDP) {
                System.out.println(" (Note: Greedy failed to find the optimal solution.)");
            } else {
                System.out.println(" (Note: Greedy also found the optimal solution.)");
            }
        } else {
            System.out.println("Result: Mismatched answers among optimal solvers!");
        }
    }
}