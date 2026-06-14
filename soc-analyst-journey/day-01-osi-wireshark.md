# Day 1 - OSI Model and Wireshark

## ICMP (Ping)
pinged c 4 8.8.8.8
### Layers Observed
- Ethernet II (Layer 2)
- IPv4 (Layer 3)
- ICMP (Layer 3)

### Primary Layer
Layer 3

### IOC Information
- Source IP -10.11.171.237
- Destination IP - 8.8.8.8
- ICMP Type - ICMP Type 3: Destination Unreachable
- MAC Addresses -Source MAC- e0:d5:5d:79:fe:64
   -Destination MAC-ae:36:4b:eb:dc:4a
---

## DNS

### Layers Observed
- Ethernet II (Layer 2)
- IPv4 (Layer 3)
- UDP (Layer 4)
- DNS (Layer 7)

### Primary Layer
Layer 7

### IOC Information
- Queried Domain -google.com
- DNS Server IP - 10.11.171.227
- Returned IP Address: 142.251.140.238
- Source IP - 10.11.171.223 
- Transport Protocol: UDP
---

## HTTP

### Layers Observed
- Ethernet II (Layer 2)
- IPv4 (Layer 3)
- TCP (Layer 4)
- HTTP (Layer 7)

### Primary Layer
Layer 7

### IOC Information
- Host Header- example.com
- URL Requested - Http/1.1/
- Source IP - 10.11.171.237
- Destination IP - 104.20.23.154
- User-Agent - curl/8.19.0
- TCP Ports -Source port>33486
   -Destination port>80
---

## Lessons Learned

Wireshark shows how protocols are encapsulated through multiple OSI layers. A SOC analyst can use IP addresses, domains, ports, URLs, and protocol details as Indicators of Compromise (IOCs) during investigations.

Save:
