# Day 6 — OS

**Topic:** Processes

---

## 1. What is a Process Control Block (PCB)?

### Answer

A process control block is the record the operating system keeps for one process. It holds everything needed to pause that process and resume it later.

- The operating system creates a PCB when it creates the process, and it removes the PCB when the process ends.
- The PCB stores the process id, the current state, the program counter, and the saved CPU registers.
- It stores where the process's memory lives, which files it has open, and its scheduling information, such as its priority.
- It can also store accounting information, such as how much CPU time the process has used.
- A context switch saves the running process into its PCB and loads the next process from its own PCB. That is why the block exists.
- One process has one PCB. A list or table of these blocks is how the operating system knows every process it is managing.

### Interview

A process control block is the operating system's record of one process. It stores the process id, the state, the program counter, the registers, the memory information, the open files, and scheduling details such as priority. During a context switch the system saves the current process into its PCB and restores the next process from its PCB. There is one PCB for each process.

#### Example

Ali's browser is in the running state. He then opens a file, so the browser must wait for the disk. The operating system saves the browser's program counter and registers into the browser's PCB, marks that PCB as waiting, and loads the PCB of the next ready process. When the disk finishes, the browser's PCB is marked ready, and a later context switch restores those saved registers so the browser continues from the same instruction.

---

## 2. What is a Process ID (PID)?

### Answer

A process id is the number the operating system gives a process so that process can be named.

- The number is an integer. It is unique among the processes that exist at the same time.
- Commands and other processes use the PID to refer to that process. `ps` lists it. A stop request is sent to a PID.
- The operating system also stores the parent process id, the PPID. That number says which process started this one.
- PID 1 is the first process the system starts. Other processes descend from it.
- After a process ends, its PID can later be given to a new process. The number identifies the current process, not every process that has ever run.
- The PID is one of the fields stored in the process control block.

### Interview

A PID is the unique integer the operating system assigns to a running process. Tools and other programs use it to identify that process, for example to list it or stop it. The PPID is the id of the parent that started it. PID 1 is the first process. The number stays unique only while that process exists, and it can be reused after the process ends. The PID is stored in the process control block.

#### Example

Ali opens a browser and the operating system assigns it PID 4412. Its parent is the desktop process, so the PPID is that desktop process's id. `ps` shows 4412 beside the browser. When Ali quits the browser, 4412 is free, and a later program may receive 4412 as its own PID.
