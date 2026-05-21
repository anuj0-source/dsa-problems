# My Placement & AI-Era Engineering Roadmap

> Goal: Become a **Full-Stack AI Product Engineer** with deep **Backend + Distributed Systems** expertise, strong **DSA fundamentals**, and **AI fluency** — placement-ready in 6 months.
>
> Primary stack: **TypeScript / Node.js**
> Secondary stack: **Python (FastAPI + AI libs)**
> DSA language: **Java** (already strong here)

---

## Table of Contents
1. [The Big Picture](#the-big-picture)
2. [Skill Tracks](#skill-tracks)
3. [DSA Track (Java)](#dsa-track-java)
4. [Backend Track (TypeScript)](#backend-track-typescript)
5. [Distributed Systems Track](#distributed-systems-track)
6. [AI / GenAI Track](#ai--genai-track)
7. [Python Crash Track](#python-crash-track)
8. [System Design Track](#system-design-track)
9. [DevOps Essentials](#devops-essentials)
10. [Projects to Build](#projects-to-build)
11. [6-Month Timeline](#6-month-timeline)
12. [Resources](#resources)
13. [Interview Prep](#interview-prep)
14. [Progress Tracker](#progress-tracker)

---

## The Big Picture

In 2026, companies don't want "basic students" anymore. They want engineers who can:
- Build and ship real systems end-to-end
- Use AI tools as a force multiplier (not a replacement)
- Understand fundamentals deeply (DSA, OS, DBMS, networks)
- Specialize in ONE area while being competent in adjacent ones

**My specialization:** Backend + Distributed Systems + AI Application Layer
**My differentiator:** Bilingual stack (TS primary + Python secondary) + production-grade projects + DSA strength

```
                  ┌──────────────────────────────┐
                  │   FULL-STACK AI ENGINEER     │
                  └──────────────┬───────────────┘
                                 │
   ┌──────────────┬──────────────┼──────────────┬──────────────┐
   │              │              │              │              │
   ▼              ▼              ▼              ▼              ▼
 DSA          Backend       Distributed       AI Apps        DevOps
(Java)        (TS/Node)      Systems         (TS + Py)      (Docker/K8s)
```

---

## Skill Tracks

| Track | Priority | Time/Week | Months Active |
|---|---|---|---|
| DSA (Java) | High | 5 hrs | All 6 months |
| Backend (TS) | Critical | 12 hrs | Month 1–4 |
| Distributed Systems | Critical | 6 hrs | Month 2–6 |
| System Design | Critical | 4 hrs | Month 3–6 |
| AI / GenAI | High | 8 hrs | Month 4–6 |
| Python Basics | Medium | 6 hrs | Month 5 |
| DevOps | Medium | 4 hrs | Month 3–5 |
| Interview Prep | High | 6 hrs | Month 5–6 |

---

## DSA Track (Java)

**Goal:** 250–300 quality problems with patterns, not 1000 random.
**Cadence:** 30–60 min/day, every day. Non-negotiable.

### Topics to master
- [ ] Arrays & Strings (sliding window, two pointers, prefix sums)
- [ ] HashMaps & HashSets (frequency, lookup tricks)
- [ ] Recursion & Backtracking
- [ ] Binary Search (on answer, on rotated arrays, lower/upper bound)
- [ ] Linked Lists (reversal, cycle, merging)
- [ ] Stacks & Queues (monotonic stack, next greater element)
- [ ] Trees (traversal, BST, LCA, diameter)
- [ ] Heaps / Priority Queues (top K, scheduling)
- [ ] Graphs (BFS, DFS, topo sort, shortest paths, Union-Find)
- [ ] Dynamic Programming (1D, 2D, knapsack, LCS, LIS, MCM, DP on trees)
- [ ] Tries
- [ ] Bit manipulation
- [ ] Greedy
- [ ] Segment trees / Fenwick trees (advanced, optional)

### Problem-solving plan
- **Pattern-based**: NeetCode 150 → NeetCode 250
- **Company tag**: Top 50 Striver SDE Sheet
- **Contest practice**: 1 LeetCode contest / week
- Track every solved problem in a sheet (problem, pattern, time taken)

---

## Backend Track (TypeScript)

**Goal:** Master a production-grade Node/TS backend stack.

### Phase 1 — TypeScript & Language Mastery
- [ ] TypeScript: types, interfaces, generics, utility types (Partial, Pick, Omit, Record)
- [ ] `tsconfig.json` setup, strict mode
- [ ] Zod for runtime validation
- [ ] ESM vs CommonJS
- [ ] Async/await deeply (microtasks, promise chaining, error handling)

### Phase 2 — Node.js Internals
- [ ] Event loop phases (timers, poll, check, close)
- [ ] libuv basics
- [ ] Streams (Readable, Writable, Transform)
- [ ] Buffers
- [ ] `cluster` module, Worker threads
- [ ] Graceful shutdown, signals
- [ ] Memory leaks, heap snapshots

### Phase 3 — Frameworks
- [ ] Express + TS (start here)
- [ ] NestJS (enterprise / structured)
- [ ] Fastify (performance focus, optional)

### Phase 4 — Databases
- [ ] **PostgreSQL** (primary)
  - [ ] Joins, indexes (B-tree, hash, GIN)
  - [ ] Transactions, isolation levels (Read Committed → Serializable)
  - [ ] `EXPLAIN ANALYZE` and query optimization
  - [ ] Connection pooling (pgBouncer)
  - [ ] Normalization & denormalization
- [ ] **Prisma** ORM (type-safe, modern) — primary tool
- [ ] **Drizzle** (alternative, lightweight)
- [ ] Raw SQL fluency (don't be ORM-only)
- [ ] **MongoDB** + Mongoose (document DB)
- [ ] **Redis** (essential — caching, pub/sub, rate limiting, sessions)

### Phase 5 — API Design
- [ ] REST: resource modeling, status codes, versioning, HATEOAS
- [ ] GraphQL: Apollo Server, schemas, N+1 problem, DataLoader
- [ ] tRPC: end-to-end type safety
- [ ] WebSockets: Socket.IO and `ws`
- [ ] gRPC + Protocol Buffers (microservices)
- [ ] OpenAPI / Swagger documentation

### Phase 6 — Auth & Security
- [ ] JWT (access + refresh tokens)
- [ ] OAuth 2.0 (Google/GitHub login)
- [ ] Session-based auth with Redis
- [ ] Password hashing (bcrypt, argon2)
- [ ] OWASP Top 10 (SQLi, XSS, CSRF, SSRF, IDOR)
- [ ] Helmet.js, CORS, rate limiting
- [ ] Secrets management (env, Vault, AWS Secrets Manager)
- [ ] Input validation (Zod everywhere)

### Phase 7 — Caching
- [ ] Cache-aside, read-through, write-through, write-behind
- [ ] TTL strategies, cache invalidation
- [ ] Cache stampede protection
- [ ] Redis as cache + session store
- [ ] In-memory caching (LRU, node-cache)

### Phase 8 — Async & Queues
- [ ] **BullMQ** (Redis-based) — emails, image processing, scheduled jobs
- [ ] **Kafka** with `kafkajs` — event streaming
- [ ] **RabbitMQ** with `amqplib`
- [ ] Patterns: Outbox, Saga, Dead Letter Queue, Idempotency keys

### Phase 9 — Testing
- [ ] Unit tests (Vitest / Jest)
- [ ] Integration tests with test containers
- [ ] E2E tests (Supertest)
- [ ] Mocking strategies
- [ ] 80%+ coverage on critical paths

### Phase 10 — Observability
- [ ] Structured logging (Pino, Winston)
- [ ] Correlation IDs across services
- [ ] OpenTelemetry tracing
- [ ] Prometheus + Grafana metrics
- [ ] Sentry for error tracking
- [ ] Health checks (liveness, readiness)

---

## Distributed Systems Track

**Goal:** Build intuition for systems that survive failures and scale to millions.

### Foundational Concepts
- [ ] **CAP theorem** + PACELC
- [ ] **ACID vs BASE**
- [ ] Consistency models: strong, eventual, causal, read-your-writes, monotonic reads
- [ ] **Linearizability vs Serializability** (know the difference)

### Communication
- [ ] Sync (REST, gRPC) vs Async (queues, streams)
- [ ] Service discovery (DNS, Consul, K8s services)
- [ ] API Gateway pattern
- [ ] Service mesh (Istio, Linkerd) — high-level only
- [ ] Backpressure handling

### Coordination & Consensus
- [ ] Paxos (high-level)
- [ ] **Raft** (deeply — leader election, log replication)
- [ ] 2PC and 3PC
- [ ] Vector clocks, Lamport timestamps
- [ ] ZooKeeper, etcd, Consul

### Storage at Scale
- [ ] **Replication**: master-replica, multi-master, sync vs async, replication lag
- [ ] **Sharding**: range-based, hash-based, **consistent hashing**
- [ ] Hot partitions, resharding
- [ ] Storage engines: B-trees vs LSM trees
- [ ] WAL (Write-Ahead Log)
- [ ] MVCC (Postgres internals)

### Distributed Transactions
- [ ] 2PC and its limitations
- [ ] **Saga pattern** (choreography vs orchestration)
- [ ] **Outbox pattern**
- [ ] Idempotency keys

### Failure Handling
- [ ] Retries + exponential backoff + jitter
- [ ] Circuit breakers
- [ ] Bulkheads
- [ ] Dead Letter Queues
- [ ] Graceful degradation
- [ ] Chaos engineering basics
- [ ] Blue-green & canary deployments

### Must-Know Algorithms / Structures
- [ ] **Consistent hashing**
- [ ] **Bloom filters**
- [ ] **HyperLogLog**
- [ ] Count-Min sketch
- [ ] **Merkle trees**
- [ ] Gossip protocol
- [ ] Quorum reads/writes (N, R, W)
- [ ] Heartbeats & failure detectors

### Foundational Papers
- [ ] Google MapReduce (2004)
- [ ] Amazon Dynamo (2007)
- [ ] Google Spanner (2012)
- [ ] Raft paper (2014)
- [ ] Kafka paper

---

## AI / GenAI Track

**Goal:** Build production-grade AI applications using TS-first stack.

### Phase 1 — Fundamentals
- [ ] How LLMs work (high-level: tokens, embeddings, attention, context windows)
- [ ] Prompt engineering: zero-shot, few-shot, chain-of-thought
- [ ] System prompts, role design
- [ ] Temperature, top-p, top-k, max tokens
- [ ] Function calling / tool use
- [ ] Structured output (JSON mode, Zod schemas)

### Phase 2 — TS-First AI Stack
- [ ] **Vercel AI SDK** (the React of AI apps)
- [ ] **OpenAI SDK** for TS
- [ ] **Anthropic SDK** for TS
- [ ] **LangChain.js**
- [ ] **LlamaIndex.ts**
- [ ] Streaming responses (SSE)
- [ ] Multi-provider abstraction

### Phase 3 — RAG (Retrieval-Augmented Generation)
- [ ] Embeddings (OpenAI, BGE, Jina)
- [ ] Vector DBs: **Pinecone**, **Qdrant**, **Weaviate**, **pgvector**
- [ ] Chunking strategies (fixed, semantic, recursive)
- [ ] Retrieval strategies (top-k, MMR, hybrid search)
- [ ] Reranking (Cohere reranker, cross-encoders)
- [ ] Evaluation (faithfulness, answer relevance, context precision)

### Phase 4 — Agents
- [ ] ReAct pattern
- [ ] Tool calling
- [ ] Multi-step reasoning
- [ ] Memory (short-term, long-term)
- [ ] Agent frameworks (LangGraph, CrewAI, AI SDK agents)

### Phase 5 — Production AI
- [ ] Cost optimization (caching, model routing, semantic cache)
- [ ] Latency optimization (streaming, parallel calls)
- [ ] Observability (LangSmith, Langfuse, Helicone)
- [ ] Guardrails (input/output validation, jailbreak protection)
- [ ] Rate limiting, retry logic for LLM APIs
- [ ] Fallback model strategies

### Phase 6 — Local & Self-Hosted
- [ ] **Ollama** (local LLMs)
- [ ] **llama.cpp**
- [ ] Hugging Face Inference API
- [ ] When to use local vs API models

---

## Python Crash Track

**Goal:** Be "comfortable & shippable" — not a Python expert. ~3–4 weeks.

- [ ] Python syntax & idioms (week 1)
- [ ] Virtual envs, pip, poetry
- [ ] **FastAPI** (week 2) — build a microservice
- [ ] Type hints + Pydantic
- [ ] Basic pandas + NumPy
- [ ] **LangChain Python** (concepts transfer from JS)
- [ ] **Hugging Face Transformers** (load model, run inference)
- [ ] Just enough PyTorch (load model, no training)
- [ ] Async Python (asyncio, FastAPI async)

**Outcome:** Can build a Python AI microservice and connect it to TS backend.

---

## System Design Track

**Goal:** Whiteboard fluency on 10+ classic problems.

### Core Concepts
- [ ] Load balancing (round-robin, least-conn, consistent hashing)
- [ ] Horizontal vs vertical scaling
- [ ] Database sharding & replication
- [ ] CAP theorem in practice
- [ ] Microservices vs monolith (and when monolith wins)
- [ ] API Gateway, BFF pattern
- [ ] Circuit breakers, retries, idempotency
- [ ] Rate limiting (token bucket, leaky bucket, sliding window)
- [ ] Event-driven architecture
- [ ] CQRS & Event Sourcing (high-level)

### Classic Problems (whiteboard each one out loud)
- [ ] URL shortener (bit.ly)
- [ ] Distributed rate limiter
- [ ] Twitter / Instagram feed
- [ ] WhatsApp / chat system
- [ ] Uber / ride-sharing
- [ ] YouTube / video streaming
- [ ] Distributed cache (like Redis)
- [ ] Notification system
- [ ] Payment system (Razorpay-like)
- [ ] Web crawler
- [ ] Search autocomplete (typeahead)
- [ ] Distributed file storage (Dropbox)

---

## DevOps Essentials

**Goal:** Deploy your own services — don't be a "localhost only" engineer.

- [ ] **Docker** (deeply)
- [ ] **Docker Compose** (multi-service local dev)
- [ ] **Kubernetes basics** (pods, services, deployments, ingress)
- [ ] **GitHub Actions** for CI/CD
- [ ] **Nginx** as reverse proxy
- [ ] **PM2** for Node process management
- [ ] **Terraform** basics (IaC)
- [ ] AWS essentials: EC2, S3, RDS, SQS, Lambda, CloudFront
- [ ] Free-tier deploy targets: Railway, Render, Fly.io, Vercel
- [ ] Linux command line fluency

---

## Projects to Build

Order matters — each project layers on the previous.

### Project 1: TS URL Shortener (Month 1)
- TypeScript + Express + Postgres + Prisma
- JWT auth, rate limiting
- Redis caching with cache-aside
- Dockerized + deployed on Railway
- Tests + CI/CD via GitHub Actions
- **Skills:** REST API, DB indexing, caching, auth, deployment

### Project 2: Real-time Chat App (Month 2)
- WebSockets via Socket.IO
- Redis pub/sub for multi-instance scale
- Postgres for message persistence
- Presence tracking
- Typing indicators
- **Skills:** Real-time, pub/sub, scaling stateful services

### Project 3: Mini Food-Delivery Backend (Month 3)
- 3 microservices: orders, restaurants, notifications
- Kafka for async events
- BullMQ for delayed jobs
- API gateway
- Distributed tracing
- **Skills:** Microservices, event-driven architecture, observability

### Project 4: Distributed Rate Limiter (Month 4)
- Token bucket algorithm
- Distributed across multiple servers using Redis
- Handles Redis failure gracefully
- Load tested to 10K RPS
- **Skills:** Distributed algorithms, fault tolerance, performance

### Project 5: AI RAG Chatbot (Month 4–5)
- Next.js + Vercel AI SDK + Pinecone + OpenAI
- Document ingestion pipeline
- Streaming responses
- Auth + per-user rate limits
- LangSmith observability
- **Skills:** AI app dev, RAG, vector search, streaming

### Project 6 (Capstone): AI-Powered SaaS (Month 5–6)
Pick ONE:
- **AI Resume Builder** with TS frontend + Python service for parsing
- **AI Customer Support** with multi-tenant RAG
- **AI Code Review Bot** integrated with GitHub
- **Mini Cursor** — VSCode extension that talks to backend AI
- **AI Meeting Notes** with transcription + summarization

Must have:
- TS frontend (Next.js) + TS backend + Python AI microservice
- Postgres + Redis + Kafka or BullMQ
- Auth, billing (Stripe test mode), rate limiting
- Dockerized, deployed (AWS/Railway)
- Monitoring dashboard
- Real users (even 10 friends)
- Architecture diagram in README

---

## 6-Month Timeline

### Month 1 — TS Backend Foundations
- TypeScript mastery
- Node.js internals
- Express + Postgres + Prisma
- Redis caching
- **Project 1:** URL shortener (deployed)
- **DSA:** 60 problems (Arrays, Strings, HashMap, Two Pointers)

### Month 2 — Real-time, Auth, Caching Patterns
- WebSockets + Socket.IO
- JWT auth (access + refresh)
- Advanced Redis (pub/sub, distributed locks)
- DDIA Ch 1–3
- **Project 2:** Real-time chat app
- **DSA:** 50 problems (Linked Lists, Stacks, Recursion, Binary Search)

### Month 3 — Microservices & Async
- NestJS
- Kafka (kafkajs)
- BullMQ
- Docker + Docker Compose
- DDIA Ch 5–6 (Replication, Partitioning)
- **Project 3:** Food delivery backend
- **DSA:** 50 problems (Trees, Heaps, BST)
- **System Design:** 4 problems

### Month 4 — Distributed Systems & Scale
- DDIA Ch 7, 9 (Transactions, Consensus)
- MIT 6.824 lectures (Raft)
- Consistent hashing, Bloom filters
- Load testing with k6
- Observability (Prometheus + Grafana)
- **Project 4:** Distributed rate limiter
- **Project 5 (start):** RAG chatbot
- **DSA:** 50 problems (Graphs, DP intro)
- **System Design:** 4 problems

### Month 5 — AI Layer + Python
- Vercel AI SDK deep dive
- LangChain.js + LlamaIndex.ts
- Vector DBs (Pinecone)
- Python crash + FastAPI
- **Project 5:** Finish RAG chatbot
- **Project 6 (start):** Capstone
- **DSA:** 40 problems (DP, Backtracking)
- **System Design:** 3 problems

### Month 6 — Capstone + Interviews
- Finish capstone, ship to real users
- Polish resume around impact metrics
- Mock interviews (Pramp, Exponent)
- Apply to 5–10 companies/week with referrals
- **DSA:** Revision + contests
- **System Design:** Mocks

---

## Resources

### Books
- 📘 **Designing Data-Intensive Applications** — Martin Kleppmann ⭐
- 📘 **Database Internals** — Alex Petrov
- 📘 **Understanding Distributed Systems** — Roberto Vitillo
- 📘 **System Design Interview** Vol 1 & 2 — Alex Xu
- 📘 **Node.js Design Patterns** — Mario Casciaro
- 📘 **The Pragmatic Programmer**

### YouTube
- **MIT 6.824 Distributed Systems** — full course ⭐
- **ByteByteGo** (system design, visual)
- **Hussein Nasser** (backend protocols, DBs)
- **Martin Kleppmann's Cambridge lectures**
- **Jordan has no life** (papers explained)
- **Gaurav Sen** (system design, India-friendly)
- **Theo - t3.gg** (modern TS stack)
- **Fireship** (quick concept refreshers)

### Courses (free or worth paying for)
- MIT 6.824 (free)
- CMU 15-440 Distributed Systems (free)
- educative.io System Design Interview (paid)
- Frontend Masters (TS, Node)

### Engineering Blogs
- High Scalability (highscalability.com)
- Netflix Tech Blog
- Uber Engineering
- Stripe Engineering
- Discord Engineering
- Cloudflare Blog
- Meta Engineering
- LinkedIn Engineering

### Practice Platforms
- LeetCode (DSA)
- Pramp (mock interviews)
- Exponent (system design mocks)
- Cuvette (Indian startup placements)
- Wellfound / LinkedIn (job applications)

---

## Interview Prep

### What Companies Test
1. **DSA** — 250–300 problems with patterns
2. **System Design** — 1–2 rounds at senior levels
3. **Project Deep Dives** — explain trade-offs in your projects
4. **Fundamentals** — OS, DBMS, Networks basics
5. **Behavioral** — STAR method, ownership, communication

### Resume Rules
- Bullet points show **impact**, not tasks:
  - ❌ "Built a REST API using Node.js"
  - ✅ "Built a microservices URL shortener handling 1K RPS using Express, Redis (95% cache hit rate), and Postgres with read replicas. Reduced p99 latency from 800ms to 80ms."
- Numbers can be small but must be **real and measured**
- 1-page resume, no fluff
- GitHub link with pinned, polished projects

### Application Strategy
- **Referrals > cold apply** (10x conversion rate)
- LinkedIn outreach: 5 personalized DMs/day
- Apply broad: product companies, startups, AI-first companies, GCCs, foreign remote
- After every rejection: ask "what should I improve?"

---

## Progress Tracker

Update weekly. Be honest with yourself.

### Week-by-Week Log
| Week | Focus | DSA solved | Topics learned | Project progress |
|---|---|---|---|---|
| W1 | | | | |
| W2 | | | | |
| W3 | | | | |
| W4 | | | | |

### Monthly Milestones
- [ ] **Month 1:** URL shortener live + 60 DSA problems
- [ ] **Month 2:** Chat app live + 110 DSA problems total
- [ ] **Month 3:** Food delivery backend + 4 system designs done
- [ ] **Month 4:** Rate limiter + RAG chatbot started + Raft understood
- [ ] **Month 5:** RAG chatbot done + Python proficient + capstone started
- [ ] **Month 6:** Capstone shipped + interviewing actively

---

## Non-Negotiables

These are the habits that matter more than any framework or tool:

1. **Ship every month.** A deployed v0 beats a perfect v∞ in your head.
2. **DSA daily.** Even 30 minutes counts. Streaks compound.
3. **Read code, not just write it.** Pick one open-source TS backend repo and read it monthly.
4. **Write about what you learn.** Even 3 short notes per week. Forces clarity.
5. **One mock interview per week** in months 4–6.
6. **Sleep, exercise, eat.** Burnout kills more careers than skill gaps.

---

## Final Mindset

> The students who get placed in 2026 aren't the smartest. They're the ones who:
> - Specialize deep in one area
> - Build real, deployed projects
> - Use AI as leverage, not crutch
> - Communicate clearly
> - Show up every day

Stay consistent. The roadmap above takes ~6 months at 30–40 hrs/week. Adjust the pace, not the standards.

**Start date:** _____________
**Target placement window:** _____________
