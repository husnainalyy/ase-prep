# Day 5 — Computer Networks

**Topic:** OSI and TCP/IP Models

---

## 1. What is the OSI model?

### Answer

The OSI model is a picture of how data moves through a network, split into seven layers. Each layer has one job and talks to the layers next to it.

- OSI stands for Open Systems Interconnection. It is a reference model from ISO, not a single piece of software.
- The split lets different companies build hardware and software that still work together, because each layer has an agreed job.
- A layer uses the layer below it and provides a service to the layer above it.
- When something fails, you can ask which layer failed: the cable, the local delivery, the route, or the application.
- The Internet runs on the TCP/IP model, which uses fewer layers. OSI is the model interviews use to name the jobs. TCP/IP is the model the Internet implements.

### Interview

The OSI model is a seven-layer reference model for network communication. Each layer has one responsibility, from the physical cable up to the application the user touches. It is a teaching and design model, so devices from different vendors can be discussed and built against the same layers. The Internet itself uses TCP/IP, which groups the same work into fewer layers.

#### Example

Ali's laptop and a web server were made by different companies. The laptop can still load the page because both sides follow the same layering: an application message is carried by transport, then by IP, then by the local link, then by the cable or Wi-Fi.

---

## 2. Explain all seven layers of the OSI model.

### Answer

The seven layers are numbered from the application down to the cable. A message passes down these layers on the way out and up them on the way in.

- **7. Application:** the layer the user and the program see. HTTP, HTTPS, FTP, SMTP, and DNS belong here. The browser's request for a page starts here.
- **6. Presentation:** puts the data into an agreed form. Translation, compression, and encryption are the textbook jobs of this layer.
- **5. Session:** opens, manages, and closes a conversation between two programs. It can place checkpoints so a long transfer can resume.
- **4. Transport:** moves data between two programs. TCP is reliable and checks that the pieces arrived. UDP is faster and does not. Ports live here, such as 443 for HTTPS. The piece of data is called a segment.
- **3. Network:** chooses the path between networks. IP addresses and routers live here. The piece of data is called a packet.
- **2. Data link:** delivers a frame across one local link. MAC addresses and switches live here. It also detects errors on that link.
- **1. Physical:** sends bits over the medium. Cables, radio, voltages, and connectors live here.
- Memory line, from layer 7 down to layer 1: All People Seem To Need Data Processing.
- The names of the pieces, from the top down to the wire: data, segment, packet, frame, bits.

### Interview

From the top, layer 7 is Application, where HTTP, DNS, and email live. Layer 6 is Presentation, for format, compression, and encryption. Layer 5 is Session, which opens and closes the conversation. Layer 4 is Transport, where TCP and UDP and port numbers live. Layer 3 is Network, where IP addresses and routing live. Layer 2 is Data Link, where MAC addresses, frames, and switches live. Layer 1 is Physical, the bits on the cable or Wi-Fi. The memory line is All People Seem To Need Data Processing. The data units are data, segment, packet, frame, and bits.

#### Example

Ali opens `https://example.com`. The browser builds an HTTP request at the application layer. Presentation handles the encryption for HTTPS. Session keeps that conversation going. Transport sends TCP segments to port 443. Network addresses the packets with IP addresses, and routers forward them. On each hop, the data link layer builds a frame with MAC addresses, and the physical layer sends the bits over Wi-Fi or a cable. The server walks the same layers in reverse and returns the page.
