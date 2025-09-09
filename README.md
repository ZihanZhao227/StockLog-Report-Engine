# StockLog-Report-Engine

## Overview
A Java 17 project that **parses, validates, and reports** stock market logs.  
Given a log file containing global bounds and per-company price sequences, the engine generates:
- `Report.txt` — range compliance report per company
- `ReportMax.txt` — the maximum price per company

This project implements six classes: `Company`, `Report`, `Validator`, `DataSystem`, `InvalidPriceException`, and `WrongFormatException`. :contentReference[oaicite:0]{index=0}

## Input & Output

### Log File Format
The input log file follows a strict template:
- Max:[Maximum Price]
- Min:[Minimum Price]
- CompanyNumber:[Number of companies in this file]
- [Company Name]:[Price list] # repeated CompanyNumber times

**Example**
- Max:1000
- Min:100
- CompanyNumber:2
- GameStart:200,300,120,300
- RedBerry:200,800,80,1000,0,10,20,10,9,3
- (Exactly one Max and one Min per file; any number of companies and any number of prices per company.) :contentReference[oaicite:1]{index=1}

## Generated Reports

### Report.txt
- If **all** prices for a company are within `[Min, Max]`, print  
  `All prices are within the range.`
- Otherwise, print one line **per violation**:  
  `[Above Maximum/Below Minimum] at [position] with [price].`
- Companies appear **in the same order** as in the input log.

### ReportMax.txt
- One line per company:  
  `[CompanyName]-[MaxPrice]`
- Companies appear **in input order**.

## Components

### Company
- **Fields:** `name : String`, `prices : int[]`
- Basic getters/setters.
- The `prices` must be stored as an **array** (do **not** substitute with `ArrayList`).

### Report
- **Fields:** `minPrice : int`, `maxPrice : int`, `companyList : ArrayList<Company>`
- **Methods:**
  - `generateReport()` → produces `Report.txt`
  - `generateReportMax()` → produces `ReportMax.txt`

### Validator
- `checkPrice(int price) : int`  
  Returns the price if `price >= 0`; otherwise throws  
  `InvalidPriceException("Invalid Price Format: [price]")`.
- `checkValueFormat(String line, String valueType) : int`  
  Validates the **`Max:` / `Min:` / `CompanyNumber:`** lines. If the line doesn’t match the template for the given `valueType`, throws  
  `WrongFormatException("Invalid [valueType] error")`; otherwise returns the parsed value.
- `checkFile(String fileName) : void`  
  If the file does not exist, throws  
  `FileNotFoundException("File: [fileName] is invalid")`.

### InvalidPriceException / WrongFormatException
- Both extend `Exception`; constructors pass the message to `super(message)`.

### DataSystem (entry point)
- Contains `main(String[] args)`.  
  Reads the input log filename from `args[0]`, validates and parses the file, and **generates both** `Report.txt` and `ReportMax.txt`.  
  You may add helper methods as needed.


## Project Structure (suggested)
src/
- Company.java
- Report.java
- Validator.java
- DataSystem.java
- InvalidPriceException.java
- WrongFormatException.java
- resource/
- input0.txt
- input1.txt
- input2.txt
## Skills Demonstrated

- Robust file parsing & validation
- Exception-driven input checking
- Clean report generation & file IO
- Clear separation of concerns (model–validator–report–runner)

## Build & Run

### Command Line
```bash
javac -d out src/*.java
java -cp out DataSystem resource/input0.txt

