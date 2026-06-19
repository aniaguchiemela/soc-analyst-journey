# Day 3 — DNS as a Telemetry Source

## Objective

Analyze DNS traffic from a PCAP file to identify indicators of command-and-control (C2) activity, beaconing behavior, DNS tunneling, unusual DNS record usage, and DNS-over-TCP activity.

---

## Tools Used

* Wireshark
* tshark
* Linux Terminal

---

## DNS Statistics Summary

### Total DNS Traffic

* Total DNS Packets: 662
* Queries: 337
* Responses: 325

### Query Types

| Type  | Count |
| ----- | ----- |
| A     | 276   |
| AAAA  | 249   |
| HTTPS | 133   |
| SRV   | 4     |

### Response Codes

| Response Code | Count |
| ------------- | ----- |
| No Error      | 660   |
| SERVFAIL      | 1     |
| NXDOMAIN      | 1     |

---

## Most Frequently Queried Domains

Using:

```bash
tshark -r dns_capture.pcap -Y dns.qry.name -T fields -e dns.qry.name | sort | uniq -c | sort -nr | head
```

Results:

| Count | Domain                                    |
| ----- | ----------------------------------------- |
| 48    | [www.youtube.com](http://www.youtube.com) |
| 34    | ijdisyyursmbacibsazi.supabase.co          |
| 30    | ssl.gstatic.com                           |
| 24    | [www.google.com](http://www.google.com)   |
| 24    | fonts.gstatic.com                         |
| 22    | i.ytimg.com                               |
| 20    | [www.gstatic.com](http://www.gstatic.com) |
| 20    | googleads.g.doubleclick.net               |
| 18    | rr1---sn-huoob-5ccs.googlevideo.com       |
| 18    | play.google.com                           |

### Analysis

Most queried domains belong to Google and YouTube services and appear consistent with normal web browsing activity.

The domain:

```text
ijdisyyursmbacibsazi.supabase.co
```

appeared 34 times and was the only non-Google service among the most frequently queried domains. While unusual, there was insufficient evidence to classify it as malicious.

---

## Analyst Questions

### 1. Which Domains Were Queried Most Frequently?

Most frequent domains were YouTube, Google, and Google CDN infrastructure.

Assessment:

Normal browsing baseline established.

---

### 2. Were There Any NXDOMAIN Responses?

Yes.

* NXDOMAIN Count: 1

Assessment:

A single NXDOMAIN response is normal and does not indicate malware, domain generation algorithms (DGA), or failed beaconing.

---

### 3. Were There Any TXT Record Queries?

No.

Observed query types:

* A
* AAAA
* HTTPS
* SRV

No TXT records were observed.

Assessment:

No evidence of TXT-based command-and-control activity.

---

### 4. Were There Any Long Subdomains (>30 Characters)?

Maximum observed query name length:

```text
48 characters
```

No obviously random or encoded subdomains were identified.

Assessment:

No DNS tunneling indicators observed.

---

### 5. Did DNS Run Over TCP?

No evidence of DNS-over-TCP activity was observed.

Assessment:

DNS traffic appears to have used standard UDP transport.

---

## Additional Findings

### DNS Performance

Average DNS Response Time:

```text
323 ms
```

Maximum DNS Response Time:

```text
30,236 ms (~30 seconds)
```

While no malicious activity was identified, the maximum response time is unusually high and could indicate:

* Resolver delays
* Network congestion
* Upstream DNS issues
* Timeout behavior

This would warrant additional investigation in a production environment.

---

## Indicators of Compromise (IOC) Review

| Indicator                    | Result      |
| ---------------------------- | ----------- |
| Excessive NXDOMAIN Responses | No          |
| TXT Record Queries           | No          |
| DNS Tunneling Indicators     | No          |
| High-Entropy Domains         | No          |
| DNS Beaconing                | No Evidence |
| DNS over TCP                 | No Evidence |

---

## Detection Rule

Alert when a host repeatedly queries uncommon domains at fixed intervals, generates excessive NXDOMAIN responses, or issues DNS requests containing long high-entropy subdomains that may indicate DNS tunneling or command-and-control activity.

---

## Key Lesson

DNS is not just name resolution.

Every DNS query represents a system attempting to reach a destination. DNS logs show intent, not necessarily success. This makes DNS telemetry one of the most valuable data sources for identifying malware beaconing, command-and-control traffic, domain generation algorithms, and DNS tunneling activity.

Even though no malicious activity was identified in this capture, the exercise established a normal DNS baseline. Understanding normal behavior is essential because effective threat hunting depends on recognizing deviations from that baseline.
