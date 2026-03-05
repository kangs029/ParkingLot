## Parking Lot – Primary Functional Requirements

This project models a simple parking lot system focused on the **primary functional requirements** only.

### Supported Features

- **Find free parking spot**
  - System maintains a set of parking spots in memory.
  - For an incoming vehicle, it finds the first free spot that supports the vehicle's `VehicleType` (2‑wheeler, 4‑wheeler, heavy).

- **Handle different vehicle categories and fee structures**
  - Vehicles are categorized via `VehicleType` (`TWO_WHEELER`, `FOUR_WHEELER`, `HEAVY`).
  - Each type has its own hourly rate, applied during bill calculation.

- **Issue ticket on entry**
  - When a vehicle is assigned a spot, the system:
    - Marks the spot as occupied.
    - Creates a `Ticket` containing:
      - Ticket id
      - Vehicle id
      - Parking spot id
      - Entry time
      - Vehicle type (snapshot for billing)

- **Bill on exit (hourly basis)**
  - On exit, the vehicle presents its ticket id.
  - The system:
    - Looks up the `Ticket`.
    - Computes the parking duration from `entryTime` to now.
    - Calculates the bill by multiplying the rounded-up number of hours by the rate for the ticket's `VehicleType`.

- **Vacate parking spot after billing**
  - After bill generation, the system:
    - Marks the associated parking spot as free again.
    - The spot becomes available for future vehicles.

### Out of Scope / Not Implemented Yet

- Multiple floors and multiple entry/exit points.
- Custom parking spot selection strategies (e.g., nearest to exit, random).
- Payment methods (cash, card, etc.) and payment processing.
- Persistence to an external database (current implementation is in-memory only).


## Two main api to test
- curl --location --request GET 'http://localhost:8080/api/tickets' \
--header 'Content-Type: application/json' \
--data '{
  "id": 1,
  "type": "TWO_WHEELER"
}'

- curl --location 'http://localhost:8080/api/tickets/1/exit'