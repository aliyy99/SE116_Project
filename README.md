# Objectville 2

A text-based city simulation inspired by SimCity, built in Java as our **SE116** course project.

The city is read from a text map. Each tick, utilities and services spread across the grid, zones level up or down depending on what they receive, and the simulation prints what happened.

## How it works

Every tick runs these steps:

1. **Services:** schools, hospitals and police stations cover cells within a radius (Euclidean distance).
2. **Utilities:** power plants, water stations and internet hubs spread resources through roads and zones using **BFS**, limited by a capacity of 100.
3. **Resource pool:** population, goods and lifestyle produced in the previous tick are shared between zones.
4. **Update and produce:** each zone levels up or down (0–3) and produces its output.

| Zone | Produces | Needs to level up |
|---|---|---|
| House | Population | Electricity, water, internet → education, health, security → lifestyle |
| Industrial | Goods | Electricity, water → security → population |
| Commercial | Lifestyle | Electricity, water, internet → security → population and goods |

## Map format

Each character in the map file is one cell:

| Symbol | Cell | Symbol | Cell |
|---|---|---|---|
| `H` | House | `P` | Power Plant |
| `I` | Industrial | `W` | Water Station |
| `C` | Commercial | `T` | Internet Hub |
| `R` | Road | `S` | School (radius 4) |
| `F` | Police Station (radius 5) | `D` | Hospital (radius 3) |

Any other character is an empty cell. Example `map.txt`:

```
PRH
RRR
WTC
```

## Running

```bash
javac -d out $(find src -name "*.java")
java -cp out com.objectville.Main map.txt 10
```

The arguments are the map file and the number of ticks.

## Project structure

```
src/com/objectville/
├── Main.java          # Entry point
├── model/             # Cell types: zones, utility providers, service buildings
├── simulation/        # Grid and SimulationEngine (tick logic)
└── util/              # MapParser, BFSUtility, ResourcePool, DistanceCalculator
```

## Contributors

- [aliyy99](https://github.com/aliyy99)
- akif_pekduz
- atillayesilyilmaz1-bytea
