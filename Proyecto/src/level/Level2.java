package level;

import java.util.ArrayList;

import objects.Platform;
import objects.Obstacle;
import objects.Goal;

public class Level2 {

    private ArrayList<Platform> platforms;
    private ArrayList<Obstacle> obstacles;

    private Goal goal;

    public Level2() {

        platforms = new ArrayList<>();
        obstacles = new ArrayList<>();

        // ===== PLATAFORMAS =====

        // suelo
        platforms.add(new Platform(0, 480, 800, 40));

        // plataformas
        platforms.add(new Platform(120, 420, 120, 20));
        platforms.add(new Platform(350, 330, 120, 20));
        platforms.add(new Platform(520, 260, 120, 20));
        platforms.add(new Platform(280, 200, 120, 20));

        // ===== OBSTÁCULOS =====

        obstacles.add(new Obstacle(180, 460, 40, 20, 100, 300));

        obstacles.add(new Obstacle(420, 460, 40, 20, 350, 550));

        obstacles.add(new Obstacle(620, 460, 40, 20, 550, 750));

        // ===== META =====

        goal = new Goal(280, 140, 40, 60);
    }

    public ArrayList<Platform> getPlatforms() {
        return platforms;
    }

    public ArrayList<Obstacle> getObstacles() {
        return obstacles;
    }

    public Goal getGoal() {
        return goal;
    }
}