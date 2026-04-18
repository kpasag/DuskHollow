# Dusk Hollow

A 2D top-down action game built in Java with [libGDX](https://libgdx.com/) and the [Ashley](https://github.com/libgdx/ashley) Entity Component System framework.

## About

Dusk Hollow is a 2D action game where the player navigates through a map filled with enemies. The player must fight through slimes, goblins, and myconids using melee combat while managing their health to survive. The game uses an Entity Component System (ECS) architecture rather than traditional object-oriented inheritance, allowing flexible composition of game entities through data-driven components and systems.

## How to Play

### Requirements

- Java 25 (Microsoft Build of OpenJDK 25 recommended)
- Gradle 9.4+

### Building and Running

```
git clone https://github.com/kpasag/DuskHollow.git
cd DuskHollow
./gradlew lwjgl3:run
```

On Windows, use `gradlew.bat lwjgl3:run` instead.

### Controls

- W: Move up
- A: Move left
- S: Move down
- D: Move right
- Space: Attack
- ESC: Return to menu

### Gameplay

- Navigate through the map and fight enemies
- Enemies will chase you when you enter their aggro range
- Attack enemies with Space to defeat them
- Your HP regenerates slowly over time
- Each enemy killed adds to your score
- If your HP reaches zero, the game is over

## Architecture

Dusk Hollow uses an Entity Component System (ECS) architecture powered by the Ashley framework. Instead of using class hierarchies where a Player extends a LivingEntity that extends a GameObject, ECS separates data (Components) from logic (Systems). Entities are just IDs with a set of components attached, and systems iterate over entities that match specific component configurations each frame.

### Components

- Transform: position, size, scaling, rotation
- Graphic: texture region and color for rendering
- Move: movement speed and direction
- Physic: Box2D physics body reference
- Life: health points and regeneration rate
- Attack: damage, delay, and sound effect
- Animation2D: sprite animation state and atlas reference
- Facing: current direction the entity faces
- Controller: marks an entity as player-controlled
- EnemyAI: aggro range and attack cooldown for enemy behavior
- CameraFollow: marks the entity the camera should follow
- Fsm: finite state machine for animation state transitions

### Systems (execution order)

1. ControllerSystem: reads keyboard input, updates movement direction
2. EnemyAISystem: checks distance to player, sets chase/attack behavior
3. PhysicsMoveSystem: applies movement direction to Box2D body velocity
4. FsmSystem: ticks animation state machines (idle/walk/attack transitions)
5. FacingSystem: updates facing direction based on movement
6. PhysicSystem: steps Box2D world, interpolates positions
7. AttackSystem: processes attack hitboxes, applies damage
8. LifeSystem: handles HP regeneration, death, and score tracking
9. AnimationSystem: swaps sprite frames based on animation type and direction
10. CameraSystem: follows the player entity
11. RenderSystem: Y-sorts and draws all entities with background/foreground tile layers

### Design Patterns

- Entity Component System: core architecture via Ashley framework
- Factory: TiledAshleyConfigurator creates entities from Tiled map objects
- State: AnimationState enum implements FSM for idle/walk/attack transitions
- Observer: PropertyChangeSupport for UI updates from game state changes
- Service Locator: AssetService and AudioService provide centralized resource access

## Built With

- [Java 25](https://openjdk.org/)
- [libGDX 1.14.0](https://libgdx.com/): 2D game development framework
- [Ashley 1.7.4](https://github.com/libgdx/ashley): Entity Component System framework
- [Box2D](https://box2d.org/): physics engine (via libGDX)
- [Tiled](https://www.mapeditor.org/): tile map editor
- [gdx-liftoff](https://github.com/libgdx/gdx-liftoff): project generator

## Credits

### Tutorial Reference

Game architecture and Tiled integration patterns based on Quillraven's libGDX tutorial series:
- [YouTube Playlist](https://www.youtube.com/playlist?list=PLTKHCDn5RKK8us8DL7OGqgp4rQQByiX0C)
- [GitHub Repository](https://github.com/Quillraven/mystictutorial)

### Art Assets

- [Farm RPG Asset Pack](https://emanuelledev.itch.io/farm-rpg) by EmanuelLeDev

### Authors

- Kyle Pasag
- Cedrik Melendez

COMP 2522 Object-Oriented Programming, Term Project
BCIT CST, Winter 2026
