-- Run this file once using Derby's ij tool while the Java DB server is running.
CONNECT 'jdbc:derby://localhost:1527/StudentProfilesDB;create=true'
    USER 'app' PASSWORD 'app';

CREATE TABLE Profile (
    studentID VARCHAR(20) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    programme VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    hobbies VARCHAR(255) NOT NULL,
    introduction VARCHAR(500) NOT NULL
);

DISCONNECT;
