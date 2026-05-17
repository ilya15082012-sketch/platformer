class LevelLoader {
    public static Level load(int id) {
        Level level = new Level();

        switch (id) {
            case 0 -> {
                level.platforms.add(new Platform(0, 15, "platform/2.png"));
            }
            case 1 -> {
                level.platforms.add(new Platform(0, 15, "platform/2.png"));
                level.platforms.add(new Platform(177, -53, "platform/1.png"));
                level.platforms.add(new Platform(47, -18, "platform/1.png"));
                level.physicsDecorations.add(new PhysicsDecoration(50, -41, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(74, -5, "physical_decorations/Barrel Sprite.png"));
                level.decorations.add(new Decoration(77, -14, "decorations/rocks.png"));
                level.platforms.add(new Platform(-48, 18, "platform/1.png"));
                level.platforms.add(new Platform(-101, 6, "platform/1.png"));
                level.platforms.add(new Platform(-169, 5, "platform/1.png"));
                level.hazards.add(new DamageZone(-266, 28, "hazards/lava.png", 50));
                level.platforms.add(new Platform(229, -33, "platform/1.png"));
                level.hazards.add(new DamageZone(229, -43, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(239, -43, "hazards/spike.png", 50));
                level.platforms.add(new Platform(209, -84, "platform/1.png"));
                level.physicsDecorations.add(new PhysicsDecoration(216, -100, "physical_decorations/Barrel Sprite.png"));
                level.platforms.add(new Platform(302, -34, "platform/1.png"));
                level.platforms.add(new Platform(261, -124, "platform/3.png"));
                level.platforms.add(new Platform(261, -144, "platform/3.png"));
                level.platforms.add(new Platform(329, -37, "platform/3.png"));
                level.triggers.add(new LevelExit(334, -51, 10, 10));
                level.hazards.add(new DamageZone(0, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(133, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(266, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(399, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(532, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(-133, 28, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(-266, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(-133, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(0, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(133, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(399, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(532, 48, "hazards/lava.png", 50));
                level.hazards.add(new DamageZone(266, 48, "hazards/lava.png", 50));
                level.triggers.add(new KillZone(-266, 62, 931, 10));
                level.triggers.add(new WinTrigger(52, -47, 10, 10));
                level.physicsDecorations.add(new PhysicsDecoration(50, -51, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(38, -36, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(65, -34, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(36, -50, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(67, -49, "physical_decorations/Barrel Sprite.png"));
                level.platforms.add(new Platform(38, -18, "platform/1.png"));
                level.platforms.add(new Platform(62, -18, "platform/1.png"));
                level.platforms.add(new Platform(48, -39, "platform/1.png"));
                level.platforms.add(new Platform(48, -41, "platform/1.png"));
                level.platforms.add(new Platform(48, -42, "platform/1.png"));
                level.platforms.add(new Platform(48, -43, "platform/1.png"));
                level.platforms.add(new Platform(48, -45, "platform/1.png"));
                level.platforms.add(new Platform(48, -46, "platform/1.png"));
                level.platforms.add(new Platform(49, -48, "platform/1.png"));
                level.platforms.add(new Platform(49, -50, "platform/1.png"));
                level.platforms.add(new Platform(48, -51, "platform/1.png"));
                level.platforms.add(new Platform(48, -48, "platform/1.png"));
                level.hazards.add(new DamageZone(-43, 12, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-96, 1, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-164, 0, "hazards/spike.png", 50));
                level.platforms.add(new Platform(-216, 3, "platform/1.png"));
                level.platforms.add(new Platform(-218, -20, "platform/1.png"));
                level.platforms.add(new Platform(-220, -42, "platform/1.png"));
                level.platforms.add(new Platform(-222, -59, "platform/1.png"));
                level.platforms.add(new Platform(-224, -75, "platform/1.png"));
                level.platforms.add(new Platform(-226, -90, "platform/1.png"));
                level.platforms.add(new Platform(-298, -89, "platform/1.png"));
                level.hazards.add(new DamageZone(-238, -94, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-243, -98, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-248, -102, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-252, -103, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-262, -104, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-265, -103, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -102, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-271, -100, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -95, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-266, -94, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-263, -94, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-260, -96, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-259, -98, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-261, -98, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-259, -101, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-255, -102, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-258, -102, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-258, -103, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-256, -103, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-253, -103, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-252, -102, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-250, -91, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-252, -94, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-251, -92, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-246, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-245, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-253, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-255, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-255, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-257, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-261, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-266, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-267, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-268, -90, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -92, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -93, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -95, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-270, -97, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-269, -99, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-270, -99, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-249, -95, "hazards/spike.png", 50));
                level.hazards.add(new DamageZone(-247, -90, "hazards/spike.png", 50));
                level.platforms.add(new Platform(-45, 18, "platform/1.png"));
                level.platforms.add(new Platform(-50, 18, "platform/1.png"));
                level.platforms.add(new Platform(-98, 6, "platform/1.png"));
                level.platforms.add(new Platform(-165, 5, "platform/1.png"));
                level.platforms.add(new Platform(-171, 5, "platform/1.png"));
                level.platforms.add(new Platform(-103, 6, "platform/1.png"));
                level.platforms.add(new Platform(-46, 18, "platform/1.png"));
                level.platforms.add(new Platform(-49, 18, "platform/1.png"));
                level.platforms.add(new Platform(-99, 6, "platform/1.png"));
                level.platforms.add(new Platform(-102, 6, "platform/1.png"));
                level.physicsDecorations.add(new PhysicsDecoration(51, -33, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(67, -67, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(34, -68, "physical_decorations/Barrel Sprite.png"));
                level.platforms.add(new Platform(-285, -104, "platform/1.png"));
                level.platforms.add(new Platform(-286, -102, "platform/1.png"));
                level.platforms.add(new Platform(-287, -100, "platform/1.png"));
                level.platforms.add(new Platform(-290, -98, "platform/1.png"));
                level.platforms.add(new Platform(-291, -97, "platform/1.png"));
                level.platforms.add(new Platform(-292, -95, "platform/1.png"));
                level.platforms.add(new Platform(-293, -94, "platform/1.png"));
                level.platforms.add(new Platform(-295, -92, "platform/1.png"));
                level.platforms.add(new Platform(-292, -90, "platform/1.png"));
                level.platforms.add(new Platform(-289, -90, "platform/1.png"));
                level.platforms.add(new Platform(-287, -90, "platform/1.png"));
                level.platforms.add(new Platform(-286, -92, "platform/1.png"));
                level.platforms.add(new Platform(-285, -94, "platform/1.png"));
                level.platforms.add(new Platform(-284, -97, "platform/1.png"));
                level.platforms.add(new Platform(-283, -98, "platform/1.png"));
                level.platforms.add(new Platform(-284, -89, "platform/1.png"));
                level.platforms.add(new Platform(-279, -89, "platform/1.png"));
                level.platforms.add(new Platform(-277, -96, "platform/1.png"));
                level.platforms.add(new Platform(-278, -104, "platform/1.png"));
                level.platforms.add(new Platform(-273, -108, "platform/1.png"));
                level.platforms.add(new Platform(-273, -106, "platform/1.png"));
                level.platforms.add(new Platform(-273, -109, "platform/1.png"));
                level.platforms.add(new Platform(-278, -110, "platform/1.png"));
                level.platforms.add(new Platform(-281, -108, "platform/1.png"));
                level.platforms.add(new Platform(-282, -108, "platform/1.png"));
                level.platforms.add(new Platform(-285, -110, "platform/1.png"));
                level.platforms.add(new Platform(-290, -111, "platform/1.png"));
                level.platforms.add(new Platform(-290, -111, "platform/1.png"));
                level.platforms.add(new Platform(-295, -111, "platform/1.png"));
                level.platforms.add(new Platform(-295, -111, "platform/1.png"));
                level.platforms.add(new Platform(-298, -109, "platform/1.png"));
                level.platforms.add(new Platform(-298, -111, "platform/1.png"));
                level.platforms.add(new Platform(-298, -110, "platform/1.png"));
                level.platforms.add(new Platform(-299, -106, "platform/1.png"));
                level.platforms.add(new Platform(-299, -106, "platform/1.png"));
                level.platforms.add(new Platform(-299, -105, "platform/1.png"));
                level.platforms.add(new Platform(-299, -101, "platform/1.png"));
                level.platforms.add(new Platform(-299, -95, "platform/1.png"));
                level.platforms.add(new Platform(-299, -92, "platform/1.png"));
                level.platforms.add(new Platform(-299, -92, "platform/1.png"));
                level.platforms.add(new Platform(-298, -96, "platform/1.png"));
                level.platforms.add(new Platform(-299, -98, "platform/1.png"));
                level.platforms.add(new Platform(-299, -92, "platform/1.png"));
                level.platforms.add(new Platform(-299, -89, "platform/1.png"));
                level.platforms.add(new Platform(-298, -108, "platform/1.png"));
                level.platforms.add(new Platform(-299, -110, "platform/1.png"));
                level.triggers.add(new WinTrigger(-291, -127, 10, 10));

            }

            case 2 -> {
                level.platforms.add(new Platform(0, 15, "platform/2.png"));
                level.physicsDecorations.add(new PhysicsDecoration(73, -1, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(81, -19, "physical_decorations/Barrel Sprite.png"));
                level.physicsDecorations.add(new PhysicsDecoration(90, -1, "physical_decorations/Barrel Sprite.png"));
                level.triggers.add(new LevelExit(158, 3, 10, 10));
            }
            case 3 -> {
                level.platforms.add(new Platform(0, 15, "platform/2.png"));
            }
            default -> {
                level.platforms.add(new Platform(0, 15, "platform/2.png"));
                level.physicsDecorations.add(new PhysicsDecoration(73, -1, "physical_decorations/Barrel Sprite.png"));
            }
        }

        return level;
    }
}