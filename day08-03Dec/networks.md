# Day 8 — Computer Networks

**Topic:** OSI and TCP/IP Models

---

## 1. What are encapsulation and decapsulation?

### Answer

Encapsulation adds a header as data moves down the layers. Decapsulation removes that header as data moves up the layers on the other side.

- The browser starts with the application data, such as an HTTP request.
- The transport layer puts a TCP or UDP header on it. That header holds the port numbers.
- The internet layer puts an IP header on it. That header holds the source and destination IP addresses.
- The network access layer puts a frame header on it, with the MAC addresses, and sends the bits.
- At the server, each layer removes the header it understands and passes what remains upward. The application receives the original HTTP request.
- Each layer only reads its own header. The router uses the IP header. The switch uses the frame header.

### Interview

Encapsulation wraps data with a new header at each lower layer: a transport header, then an IP header, then a frame header. Decapsulation strips those headers on the receiving side, one layer at a time, until the application has the original message. A router looks at the IP header. It does not need the HTTP text inside.

#### Example

Ali requests `https://example.com`. His laptop encapsulates the request: TCP adds port 443, IP adds the server's address, and Wi-Fi adds the router's MAC address. Each router on the path reads the IP header and forwards the packet. The server decapsulates the frame, then the IP header, then the TCP header, and the web server reads the HTTP request.

---

## 2. What are the PDU names at different OSI layers?

### Answer

A PDU is the protocol data unit, the name of the chunk of data at that layer.

- **Application, presentation, and session:** the PDU is data. These three layers do not rename it.
- **Transport:** the PDU is a segment for TCP. For UDP the usual name is a datagram.
- **Network:** the PDU is a packet. It carries the IP addresses.
- **Data link:** the PDU is a frame. It carries the MAC addresses and a trailer for error detection.
- **Physical:** the PDU is the bit stream. The frame is sent as bits on the cable or Wi-Fi.
- Memory line, from the top: data, segment, packet, frame, bits.
- On the TCP/IP model the same names apply. Application data, then a segment, then a packet, then a frame.

### Interview

The PDU names from the top of OSI are data at the upper three layers, a segment at transport, a packet at the network layer, a frame at the data link layer, and bits at the physical layer. UDP's transport PDU is often called a datagram. The memory line is data, segment, packet, frame, bits.

#### Example

Ali's HTTP request is data. TCP turns it into a segment aimed at port 443. IP turns that segment into a packet aimed at the server's IP address. The Wi-Fi card turns the packet into a frame aimed at the router's MAC address, then places the bits on the air. The server walks the names in reverse and ends with the same HTTP data.
