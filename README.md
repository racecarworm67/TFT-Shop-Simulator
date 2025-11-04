# TFT Shop & Champion Pool Simulator

This is a Java-based backend simulator that models the core logic of the Teamfight Tactics champion pool and in-game shop.

It's a portfolio project designed to demonstrate Object-Oriented Programming principles and data structure management in a way that is relevant to game development.

## What It Is

This project re-skins a classic "Deck of Cards" program into a TFT champion manager.

* **`ChampionUnit.java`**: An OOP class that represents a single champion, holding its name and cost.
* **`ChampionPool.java`**: The main "engine" that creates the entire game's champion pool. It can:
    * Populate a pool with the correct number of copies for each champion.
    * **Shuffle** the entire pool using `SecureRandom` (Fisher-Yates shuffle).
    * **"Deal"** units from the pool to simulate a 5-unit player shop.

## Core Concepts Demonstrated

* **Object-Oriented Programming (OOP):** Clear separation of data (`ChampionUnit`) and logic (`ChampionPool`).
* **Data Structures:** Using arrays (`ChampionUnit[] pool`) to manage a large collection of objects.
* **State Management:** Tracking the `currentUnitIndex` to ensure champions are correctly "removed" from the pool when dealt.
* **Secure Randomization:** Using `SecureRandom` for a high-quality, unpredictable shuffle.

## How to Run It

You can run this project directly from the command line or an IDE.

1.  Clone the repository.
2.  Open the project in an IDE.
3.  Run the `main()` method inside the **`ChampionPool.java`** file.
4.  The console will output the results of 5 simulated shop rolls.
