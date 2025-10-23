# Race Management System using Red-Black Trees

## Project Overview

This project implements a sophisticated **race management system** that efficiently tracks runners, their race times, and various performance metrics using **Red-Black Tree** data structures. The system was developed as part of a Data Structures and Algorithms course at Technion, demonstrating advanced knowledge of self-balancing binary search trees and their practical applications.

## Objectives

The primary objectives of this project were to:

1. **Implement a Red-Black Tree from scratch** with full support for insertion, deletion, search, and ranking operations
2. **Manage a racing competition** where multiple runners can participate and record multiple race times
3. **Efficiently track performance metrics** including:
   - Fastest runner by minimum time
   - Fastest runner by average time
   - Individual runner statistics (minimum time, average time)
   - Runner rankings based on different criteria
4. **Optimize for time complexity**: Ensure all operations run in O(log n) time by leveraging the balanced nature of Red-Black Trees
5. **Demonstrate advanced data structure concepts** including augmented trees (storing size information for ranking)

## What I Built

### Core Components

#### 1. **TreeRedBlack.java** - Red-Black Tree Implementation
The foundation of the entire system. This class implements a self-balancing binary search tree with the following features:

- **Insertion** with automatic rebalancing using rotations and color flips
- **Deletion** with reorganization to maintain Red-Black properties
- **Search** operations in O(log n) time
- **Ranking** functionality (finding the position of an element in sorted order)
- **Augmentation** with size information at each node for efficient rank queries
- **Average calculation** for stored elements
- **Sentinel nodes** to simplify boundary conditions

#### 2. **Node.java** - Tree Node Structure
Represents individual nodes in the Red-Black Tree with:
- Color property (red or black)
- Runner information (RunnerID)
- Left, right, and parent pointers
- Size information for ranking operations
- Reference to another tree (for nested tree structure in Race class)

#### 3. **RunnerID.java** - Abstract Base Class
An abstract class that defines the interface for runner identification:
- `isSmaller()` method for comparison operations
- `toString()` method for display purposes

#### 4. **RunnerTime.java** - Composite Key Implementation
Extends RunnerID to create a composite key combining:
- **Time**: The race time
- **ID**: The runner's identifier
- **Comparison logic**: Primarily compares by time, uses ID as a tiebreaker
- Used for organizing runners by performance metrics

#### 5. **Race.java** - Main Application Logic
The high-level interface that orchestrates three Red-Black Trees:
- **raceTree**: Maps runners to their individual race time collections
- **minTree**: Orders runners by their minimum (best) race time
- **avgTree**: Orders runners by their average race time

## How It Works

### Architecture Design

The system uses a **nested tree structure**:

```
Race
├── raceTree (TreeRedBlack)
│   └── Each node contains:
│       ├── RunnerID (key)
│       └── otherTree (TreeRedBlack) containing all race times for that runner
├── minTree (TreeRedBlack)
│   └── Nodes sorted by minimum time per runner
└── avgTree (TreeRedBlack)
    └── Nodes sorted by average time per runner
```

### Key Operations

#### Adding a Runner
```
1. Check if runner already exists (O(log n))
2. Add runner to raceTree with an empty time tree
3. Add placeholder entries (Float.MAX_VALUE) to minTree and avgTree
```

#### Recording a Race Time
```
1. Find runner in raceTree (O(log n))
2. Remove old statistics from minTree and avgTree (O(log n))
3. Add new time to runner's personal time tree (O(log m))
4. Recalculate minimum and average
5. Update minTree and avgTree with new statistics (O(log n))
```

#### Finding Fastest Runner
```
1. Access the minimum node in avgTree or minTree (O(1))
2. Extract the RunnerID from the RunnerTime wrapper
```

#### Getting Ranking
```
1. Find runner's statistics (O(log n))
2. Use augmented size information to calculate rank (O(log n))
```

## Theory Behind the Implementation

### Red-Black Tree Properties

The implementation maintains all five Red-Black Tree invariants:

1. **Every node is either red or black**
2. **The root is always black**
3. **All leaves (NIL/sentinel nodes) are black**
4. **Red nodes have black children** (no two red nodes in a row)
5. **Every path from root to leaves contains the same number of black nodes**

### Why Red-Black Trees?

Red-Black Trees were chosen for several reasons:

1. **Guaranteed O(log n) operations**: Unlike basic BSTs which can degrade to O(n), Red-Black Trees maintain balance
2. **Efficient rotations**: Only O(1) rotations needed per insertion/deletion
3. **Less strict balancing than AVL trees**: Faster insertion/deletion while maintaining good search performance
4. **Augmentation support**: Easy to add size information for ranking without breaking the balance properties

### Augmented Trees for Ranking

The implementation augments each node with a `size` field representing the number of nodes in its subtree. This enables:

- **O(log n) rank queries**: Finding the position of an element in sorted order
- **Order statistics**: Efficiently answering "which element is kth smallest?"

The size is maintained during:
- **Insertions**: Incremented along the path from root to inserted node
- **Rotations**: Recalculated for affected nodes
- **Deletions**: Decremented along the path from root to deleted node

### Sentinel Node Pattern

The use of a shared sentinel node (`TreeRedBlack.sentinel`) simplifies the code by:
- Eliminating null checks
- Providing uniform handling of tree boundaries
- Reducing edge cases in rotation and rebalancing logic

### Composite Key Design

The `RunnerTime` class demonstrates the **composite key pattern**:
- Primary key: race time (for performance-based sorting)
- Secondary key: runner ID (for breaking ties deterministically)
- This ensures consistent ordering even when times are identical

### Time Complexity Analysis

| Operation | Complexity | Explanation |
|-----------|-----------|-------------|
| Add Runner | O(log n) | Insert into raceTree, minTree, avgTree |
| Remove Runner | O(log n) | Delete from three trees |
| Add Run Time | O(log n + log m) | Search runner + insert into time tree |
| Remove Run Time | O(log n + log m) | Search runner + delete from time tree |
| Get Fastest (any metric) | O(1) | Access minimum node |
| Get Rank | O(log n) | Traverse tree using size information |
| Get Min/Avg for Runner | O(log n) | Search in raceTree |

Where:
- n = number of runners
- m = number of race times for a specific runner

### Space Complexity

- **Space**: O(n + Σm_i) where Σm_i is the total number of race times across all runners
- Three main trees plus nested trees for each runner's times

## Advanced Features

### Dynamic Statistics Maintenance

The system efficiently maintains aggregate statistics without recalculating from scratch:
- **Running averages**: Tracked using `sumElement` and `numElement` counters
- **Minimum tracking**: Maintained with `smaller` pointer for O(1) access
- **Lazy updates**: Statistics only recalculated when necessary

### Exception Handling

Robust error handling for edge cases:
- Adding duplicate runners
- Removing non-existent runners
- Removing non-existent race times
- Operating on empty data structures

### Type Safety

Uses Java's type system effectively:
- Abstract `RunnerID` allows for extensible runner identification
- Type casting with exception handling for safe downcasting
- Generic tree structure works with any `RunnerID` subclass

## Practical Applications

This race management system can be adapted for:
- **Athletic competitions**: Track and field, swimming, running events
- **Gaming leaderboards**: Maintain player rankings with multiple match scores
- **Performance monitoring**: Track metrics over time with efficient queries
- **Financial systems**: Monitor trading performance with multiple transactions
- **Academic systems**: Track student grades with ranking capabilities

## Technical Highlights

1. **Self-balancing**: Automatic tree balancing ensures consistent performance
2. **Augmentation**: Size information enables advanced queries without performance penalty
3. **Nested data structures**: Trees within trees for hierarchical data organization
4. **Sentinel pattern**: Cleaner code with fewer null checks
5. **Composite keys**: Sophisticated ordering with multiple criteria
6. **Efficient updates**: O(log n) updates to maintain multiple indices simultaneously

## Conclusion

This project demonstrates a deep understanding of:
- Advanced tree data structures and their properties
- Algorithm design and complexity analysis
- Object-oriented design patterns
- Practical application of theoretical concepts
- Trade-offs between different data structure choices

The Red-Black Tree implementation is production-quality with proper balancing, augmentation for ranking, and efficient operations suitable for real-world applications.

---

**Course**: Data Structures and Algorithms (Mivnei Netounim)  
**Institution**: Technion - Israel Institute of Technology  
**Language**: Java  
**Paradigm**: Object-Oriented Programming
