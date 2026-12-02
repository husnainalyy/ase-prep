# Day 7 — Computer Networks

**Topic:** OSI and TCP/IP Models

---

## 1. Difference between OSI and TCP/IP models.

### Answer

OSI is a seven-layer reference model used to name the jobs. TCP/IP is the four-layer model the Internet implements.

- OSI stands for Open Systems Interconnection. It comes from ISO. It describes the work. A running network does not implement OSI as its stack.
- TCP/IP is named after Transmission Control Protocol and Internet Protocol. Browsers, routers, and web servers follow it.
- OSI has seven layers: Application, Presentation, Session, Transport, Network, Data Link, and Physical.
- TCP/IP has four layers: Application, Transport, Internet, and Network Access. Some books split the bottom layer and teach five.
- OSI Application, Presentation, and Session fold into the TCP/IP Application layer. OSI Transport matches TCP/IP Transport. OSI Network matches the Internet layer. OSI Data Link and Physical fold into Network Access.
- OSI was drawn as a general model, with a separate layer for encryption and a separate layer for the conversation. TCP/IP grew from protocols that were already working, and it leaves presentation and session inside the application.

### Interview

OSI has seven layers and is the reference model for naming network jobs. TCP/IP has four layers and is the model the Internet actually uses: Application, Transport, Internet, and Network Access. The top three OSI layers sit inside the TCP/IP application layer, and the bottom two sit inside network access. OSI is the model I use to explain a job. TCP/IP is the model whose protocols I configure and debug.

#### Example

Ali's laptop loads a page from a server built by another company. Both sides run TCP/IP: HTTP in the application layer, TCP in transport, IP in the internet layer, and Wi-Fi or a cable in network access. In an interview, the same trip is described with OSI names. Encryption is called the presentation layer, the reliable delivery is called transport, and the cable is called the physical layer.

---

## 2. At which OSI layer does a router operate?

### Answer

A router operates at the Network layer, which is layer 3 of the OSI model.

- It forwards packets from one network to another. The decision uses the destination IP address.
- It looks at the packet header, chooses the next hop from its routing table, and sends the packet out that interface.
- It does its job without reading the web page, the email, or the port of the program. Those belong to higher layers.
- On the TCP/IP model this is the Internet layer. The protocol is IP.
- A home router often includes extra jobs, such as Wi-Fi and a small switch. The routing job itself remains layer 3.

### Interview

A router works at OSI layer 3, the Network layer. It forwards packets between networks by reading the destination IP address and choosing the next hop. It corresponds to the Internet layer in TCP/IP. Higher-layer data, such as the HTTP request, is carried inside the packet and is not what the router uses to choose the route.

#### Example

Ali's laptop is on a home network, and the website is on another network. His packet reaches the home router. The router reads the destination IP, finds the next hop in its routing table, and forwards the packet toward that server. It forwards the packet again at each later router. The page is still inside the packet. The routers along the path choose the route from the IP address.

---

## 3. At which OSI layer does a switch operate?

### Answer

A basic switch operates at the Data Link layer, which is layer 2 of the OSI model.

- It forwards frames inside one local network. The decision uses the destination MAC address.
- It learns which MAC address sits on which port, and it sends the frame out that port.
- It stays inside one network. Crossing into another network is the router's job, using an IP address.
- On the TCP/IP model this is the Network Access layer, together with the cable or Wi-Fi.
- A layer 3 switch can also route with IP addresses. The ordinary interview answer for a switch is layer 2. Mention the layer 3 switch when the question allows it.

### Interview

A switch works at OSI layer 2, the Data Link layer. It forwards frames on a local network by reading the destination MAC address and sending the frame out the matching port. A router works at layer 3 and uses IP addresses to move packets between networks. Some switches, called layer 3 switches, can route as well. A standard switch is layer 2.

#### Example

Ali's laptop and the office printer are plugged into the same switch. The laptop sends a frame whose destination is the printer's MAC address. The switch has learned that this MAC address is on port 4, so it sends the frame out port 4 and leaves the other ports quiet. The printer is on the same local network, so no router is involved. Reaching a server in another city would leave this switch and go to a router.
