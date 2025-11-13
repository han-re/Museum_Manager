# QUB Museum Management System

A Java-based museum management application for organizing artifacts, exhibits, and annual exhibition schedules.

## Overview

This project is a console-based application that allows museum staff to:
- Manage artifact collections (paintings, sculptures, pottery, etc.)
- Create and organize exhibits containing multiple artifacts
- Plan annual exhibition schedules across multiple halls

## Features

### Artifact Management
- **Add Artifacts**: Create new artifacts with name, type, and engagement time
- **Delete Artifacts**: Remove artifacts by ID
- **Update Artifacts**: Modify artifact details
- **Search Artifacts**: Find artifacts by ID, name, partial name, or type
- **Sort Artifacts**: View artifacts sorted by name or type

### Exhibit Management
- **Create Exhibits**: Build exhibits containing exactly 5 artifacts
- **Delete Exhibits**: Remove exhibits by ID
- **Update Exhibits**: Modify exhibit names and associated artifacts
- **Search Exhibits**: Find exhibits by ID, name, or partial name
- **Sort Exhibits**: View exhibits sorted by name

### Annual Planning
- **Schedule Exhibits**: Assign exhibits to specific months and halls (3 halls available)
- **Display Plan**: View the complete annual exhibition schedule
- **Update Schedule**: Modify exhibit placements

## Project Structure

```
part01/
├── QUBMuseum.java          # Main entry point
├── Menu.java               # Menu display system
├── Resources.java          # Configuration constants
├── Artifact.java           # Artifact model
├── ArtifactType.java       # Enum for artifact types
├── ArtifactManager.java    # Artifact CRUD operations
├── Exhibit.java            # Exhibit model
├── ExhibitManager.java     # Exhibit CRUD operations
└── AnnualPlan.java         # Annual schedule management
```

## Artifact Types

The system supports the following artifact types:
- PAINTING
- SCULPTURE
- DIGITAL
- TACTILE
- POTTERY
- TOOLS
- JEWELLERY
- WEAPONS
- TEXTILES
- CURRENCY


## Usage

### Main Menu
When you start the application, you'll see the main menu with four options:
1. Manage Artifacts
2. Manage Exhibits
3. Manage Annual Schedule
4. Exit

### Managing Artifacts
Select option 1 from the main menu to:
- Add new artifacts with details (name, type, engagement time in minutes)
- Delete existing artifacts
- Update artifact information
- Search and filter artifacts

### Managing Exhibits
Select option 2 from the main menu to:
- Create exhibits by selecting 5 artifacts
- Delete or update existing exhibits
- Search for specific exhibits

### Annual Planning
Select option 3 from the main menu to:
- Assign exhibits to specific months (1-12) and halls (1-3)
- View the complete annual schedule
- Update exhibit placements

## Validation Rules

- **Artifact Name**: Cannot be empty
- **Engagement Time**: Must be between 0 and 1440 minutes (24 hours)
- **Exhibit Artifacts**: Must contain exactly 5 artifacts
- **Annual Plan**: 12 months, 3 halls per month

## Design Patterns

- **Inheritance**: `ExhibitManager` extends `ArtifactManager`
- **Composition**: `Exhibit` contains `ArrayList<Artifact>`
- **Encapsulation**: Private fields with public getters/setters
- **Exception Handling**: Robust validation and error handling

## Future Enhancements

- Database integration for persistent storage
- GUI interface using JavaFX or Swing
- Report generation (PDF/CSV export)
- Multi-user support with authentication
- Advanced search filters and statistics

## Development Notes

This project was developed as part of a programming coursework assignment. ChatGPT was used to assist with:
- Debugging support and error resolution
- Sorting algorithm implementation
- Exception handling best practices


## Author

Developed as part of QUB coursework

## Acknowledgments

- ChatGPT for debugging assistance and code optimization
- QUB for project requirements and specifications