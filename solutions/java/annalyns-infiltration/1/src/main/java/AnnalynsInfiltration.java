class AnnalynsInfiltration {
    public static boolean canFastAttack(boolean knightIsAwake) {
        return !knightIsAwake;
    }

    public static boolean canSpy(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake) {
        return knightIsAwake || archerIsAwake || prisonerIsAwake;
    }

    public static boolean canSignalPrisoner(boolean archerIsAwake, boolean prisonerIsAwake) {
        return !archerIsAwake && prisonerIsAwake;
    }

    public static boolean canFreePrisoner(boolean knightIsAwake, boolean archerIsAwake, boolean prisonerIsAwake, boolean petDogIsPresent) {
        boolean[] statuses = {knightIsAwake, archerIsAwake, prisonerIsAwake};
        int totalAwake = getTotalAwake(statuses);

        if (petDogIsPresent) {
            if (archerIsAwake && totalAwake == 1) {
                return false;
            }

            if ((prisonerIsAwake || knightIsAwake) && totalAwake == 1) {
                return true;
            }

            if (!archerIsAwake && totalAwake == 2) {
                return true;
            }

            if (totalAwake == 0) {
                return true;
            }
        } else {
            if (totalAwake == 1 && prisonerIsAwake) {
                return true;
            }

            if (!archerIsAwake && totalAwake == 2) {
                return false;
            }
        }

        return false;
    }

    private static int getTotalAwake(boolean[] statuses) {
        int totalAwake = 0;

        for (boolean status : statuses) {
            if (status) {
                totalAwake++;
            }
        }

        return totalAwake;
    }
}
