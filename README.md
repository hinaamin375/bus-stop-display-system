# Bus Stop Display System

A Java-based bus stop information display simulator that implements the Observer design pattern to provide real-time bus arrival information. The system simulates a digital bus stop display showing expected bus arrivals, routes, destinations, and delays.

## 📋 Features

- **Observer Pattern Implementation**: Demonstrates the Subject-Observer design pattern with bus stop displays as observers
- **Real-time Updates**: Simulates dynamic bus arrival updates with delay notifications
- **CSV Data Integration**: Reads bus routes, stop information, and timetables from CSV files
- **Multi-route Support**: Handles multiple bus routes calling at the same stop
- **Time Management**: Custom time handling for scheduling and arrival predictions
- **Delay Simulation**: Simulates real-world bus delays and updates displays accordingly

## 🛠️ Technologies Used

- **Language**: Java
- **Build Tool**: Apache Ant (NetBeans)
- **Design Pattern**: Observer Pattern
- **Data Format**: CSV files for configuration

## 📁 Project Structure

```
BusStopDisplay/
├── src/
│   └── busstopdisplay/
│       ├── BusStopDisplay.java      # Observer implementation - main display logic
│       ├── Simulator.java           # Subject implementation - simulates bus movements
│       ├── Observer.java            # Observer interface
│       ├── Subject.java             # Subject interface
│       ├── ExpectedBus.java         # Bus information model
│       ├── Route.java               # Route information model
│       ├── Time.java                # Time handling utility
│       ├── BusStatus.java           # Bus status enumeration
│       ├── RoutesAndStopInfoParser.java  # CSV parser for routes and stops
│       ├── TimetableParser.java     # CSV parser for timetables
│       └── Demo.java                # Main demo application
├── routes.csv                       # Bus routes data
├── stop_info.csv                    # Bus stop information
├── timetable.csv                    # Bus schedules
└── build.xml                        # Ant build configuration
```

## 🚀 How to Build and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Apache Ant (if building from command line)
- NetBeans IDE (optional)

### Building the Project

**Using NetBeans:**
1. Open the project in NetBeans
2. Right-click on the project and select "Build"
3. Run the `Demo.java` file

**Using Command Line:**
```bash
# Build the project
ant compile

# Run the demo
ant run
```

### Running the Demo
```bash
cd build/classes
java busstopdisplay.Demo
```

## 📊 Data Files Format

### routes.csv
```
RouteNumber,Destination,Origin
3,Vila Nova,Centennial park
6,Constantine Street,New Troy Boulevard
```

### stop_info.csv
```
StopID,StopName
BS05,Sweetspot
```

### timetable.csv
```
RouteNumber,Time1,Time2,Time3,...
3,08:11,09:11,10:11,11:11,...
```

## 🎯 How It Works

1. **Initialization**: The system reads bus routes, stop information, and timetables from CSV files
2. **Observer Registration**: Bus stop display registers itself as an observer to the simulator
3. **Simulation**: The simulator generates bus events (arrivals, delays) at different times
4. **Notification**: When a bus status changes, all registered displays are notified
5. **Display Update**: Each display updates its information showing the next expected buses

## 🏗️ Design Pattern: Observer

The project demonstrates the Observer design pattern:
- **Subject**: `Simulator` class manages the state and notifies observers
- **Observer**: `BusStopDisplay` class receives updates when bus status changes
- **Decoupling**: Displays are loosely coupled with the simulator, allowing easy addition of new displays

## 📝 Example Output

```
After change
Expected Bus: Route 3 to Vila Nova at 08:15 (Delay: 2 min)
Expected Bus: Route 6 to Constantine Street at 08:18 (Delay: 0 min)
Expected Bus: Route 12 to Topaz Lane at 08:37 (Delay: 0 min)
```

## 🔄 Future Enhancements

- Add GUI interface for visual display
- Implement real-time data integration
- Add more sophisticated delay prediction algorithms
- Support for multiple stops simultaneously
- Database integration instead of CSV files
- REST API for remote displays

## 👤 Author

Created as a demonstration of object-oriented design principles and the Observer pattern.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🤝 Contributing

Contributions, issues, and feature requests are welcome! Feel free to check the issues page.
