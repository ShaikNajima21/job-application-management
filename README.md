\# Job Application Management System



A REST API where recruiters post jobs, and candidates apply and track their status.



\## Tech

Java, Spring Boot, Spring Security, JWT, Spring Data JPA, MySQL, Maven



\## Features

\- Register and login with hashed passwords and JWT

\- Separate access for recruiters and candidates

\- Post and search jobs, apply, and track status

\- Input validation and error handling



\## Run

1\. Create a MySQL database named `jobportal`.

2\. Set the `DB\_PASSWORD` and `JWT\_SECRET` (32+ characters) environment variables.

3\. Run `JobportalApplication`.



\## APIs

| Method | URL | Who |

|---|---|---|

| POST | /api/auth/register | Anyone |

| POST | /api/auth/login | Anyone |

| GET | /api/jobs?keyword= | Anyone |

| POST | /api/jobs | Recruiter |

| POST | /api/jobs/{id}/apply | Candidate |

| GET | /api/applications | Candidate |

| PATCH | /api/applications/{id}/status?status= | Job owner |

