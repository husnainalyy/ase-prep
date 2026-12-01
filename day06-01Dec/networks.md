# Day 6 — Computer Networks

**Topic:** OSI and TCP/IP Models

---

## 1. What is the TCP/IP model?

### Answer

The TCP/IP model is the layered description of how the Internet actually moves data. It is the practical model. The OSI model is the seven-layer reference used to name the jobs.

- TCP/IP is named after Transmission Control Protocol and Internet Protocol, the two protocols at its center.
- It groups the work into four layers. Some textbooks split the bottom layer and teach five. The interview answer for this question is four.
- Each layer uses the layer below it. An application does not build IP packets or frames itself.
- The Internet, a home router, and a web server implement this model. They do not implement OSI as a running stack.
- OSI is still useful because its seven names are more precise. TCP/IP is the one whose protocols you configure and debug.

### Interview

The TCP/IP model is the four-layer model the Internet uses. It is named after TCP and IP. Application data passes down through transport, then the internet layer, then the network access layer. OSI has seven layers and is the reference model for describing the jobs. TCP/IP has fewer layers and is the model that real networks implement. Some books split the bottom layer and describe five layers instead of four.

#### Example

Ali's laptop and a website can communicate even though different companies built them. Both sides follow TCP/IP: the browser speaks HTTP, TCP carries the bytes, IP addresses the packets, and Wi-Fi or a cable carries the frames on each hop.

---

## 2. What are the four layers of the TCP/IP model?

### Answer

From the program down to the wire, the four layers are Application, Transport, Internet, and Network Access.

- **Application:** the protocols a program uses. HTTP, HTTPS, DNS, FTP, and SMTP live here. This one layer covers the OSI application, presentation, and session layers.
- **Transport:** carries data between two programs. TCP checks delivery and keeps order. UDP sends faster and does not. Port numbers live here. This matches the OSI transport layer.
- **Internet:** addresses packets and chooses the path between networks. IP and routers live here, along with ICMP. This matches the OSI network layer.
- **Network Access:** delivers frames across one local link and sends the bits. MAC addresses, switches, cables, and Wi-Fi live here. This layer covers the OSI data link and physical layers. It is also called the Link layer or the Network Interface layer.
- Memory line, from the top: Application, Transport, Internet, Network Access.
- A five-layer textbook splits Network Access into Data Link and Physical. The jobs are the same.

### Interview

The four layers, from the top, are Application, Transport, Internet, and Network Access. Application holds HTTP, DNS, and the other program protocols, and it covers the top three OSI layers. Transport is TCP and UDP, with port numbers. Internet is IP and routing. Network Access covers the local link and the physical medium, including MAC addresses, switches, cables, and Wi-Fi. The memory line is Application, Transport, Internet, Network Access.

#### Example

Ali opens `https://example.com`. The browser's HTTP request starts at the application layer. TCP, at the transport layer, sends it to port 443 and checks that the pieces arrive. IP, at the internet layer, addresses the packets and the routers forward them. On each hop, the network access layer puts the packet in a frame and sends the bits over Wi-Fi or a cable. The server walks the four layers upward and returns the page.
