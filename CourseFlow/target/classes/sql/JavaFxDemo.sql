
/*-------------------------------------------------------------------------------------*/
CREATE TABLE tblstaff (
	staffid INT NOT NULL AUTO_INCREMENT,
	firstname VARCHAR(50) NULL,
	lastname VARCHAR(50) NOT NULL,
	street VARCHAR(50) NOT NULL,
	country VARCHAR(50) NOT NULL,
	mobilephone CHAR(14) NOT NULL,
	email VARCHAR(50) NULL,
	role VARCHAR(50) NOT NULL,
	active TINYINT NOT NULL,
	PRIMARY KEY (staffid),
	UNIQUE INDEX staffid_UNIQUE (staffid ASC) VISIBLE
);

/*-------------------------------------------------------------------------------------*/
INSERT INTO tblstaff (staffid, firstname, lastname, street, country, mobilephone, email, role,  active)

VALUES
	(null, 'John', 'Jones', '15 Century Drive', 'Trinidad', '(868) 785-6247', 'johnjones@gmail.com', 'Admin',  1),
    (null, 'Caitlin', 'Clarke', 'St. Marys Road', 'Trinidad', '(868) 687-4422', 'caitlinclarke@gmail.com', 'Admin',  1),
    (null, 'Mary', 'Pierce', 'Pennyless Avenue','Trinidad', '(868) 625-2247', 'marypierce@gmail.com', 'Admin',  1)
;

/*-------------------------------------------------------------------------------------*/
CREATE TABLE tbluser (
	userid INT NOT NULL AUTO_INCREMENT,
	username VARCHAR(50) NOT NULL,
	password VARCHAR(50) NOT NULL,
	userrole VARCHAR(50) NOT NULL,
	staffid INT NOT NULL,
	active TINYINT NOT NULL,
	PRIMARY KEY (userid),
	UNIQUE INDEX userid_UNIQUE (userid ASC) VISIBLE,
	UNIQUE INDEX staffid_UNIQUE (staffid ASC) VISIBLE,
	CONSTRAINT staffid
	FOREIGN KEY (staffid) REFERENCES tblstaff(staffid)
	ON DELETE NO ACTION
    ON UPDATE NO ACTION
);

/*-------------------------------------------------------------------------------------*/
INSERT INTO tbluser
	(userid,username,password,userrole,staffid,active)
VALUES
	(null,'jjones','pass','Admin', 1, 1),
	(null,'cclarke','pass','Admin', 2, 1),
	(null,'mpierce','pass','Admin', 3, 1)
;





-------------------------------------
-- CREATE TBLSTUDENT
CREATE TABLE tblstudent (
  studentid INT NOT NULL AUTO_INCREMENT,
  studentfirstname VARCHAR(45) NOT NULL,
  studentlastname VARCHAR(45) NOT NULL,
  studentcourse VARCHAR(45) NOT NULL,
  studenttype VARCHAR(45) NOT NULL,
  studentactive TINYINT NOT NULL,
  
  PRIMARY KEY (studentid),
  UNIQUE INDEX studentid_UNIQUE (studentid ASC) VISIBLE);
  
  
  ------------------------------------------------------------------------------------
INSERT INTO courseflow.tblstudent
(studentid, studentfirstname, studentlastname, studentcourse, studenttype, studentactive)
VALUES
(null, "Jerry", "Samspon", "Computer Literacy", "Student", 1);


  ------------------------------------------------------------------------------------
DROP TABLE IF EXISTS tblstudent;

CREATE TABLE tblstudent (
  studentid INT NOT NULL AUTO_INCREMENT,
  studentfirstname VARCHAR(45) NOT NULL,
  studentlastname VARCHAR(45) NOT NULL,
  studentaddress VARCHAR(100),
  studentcountry VARCHAR(45),
  studentphone VARCHAR(20),
  studentemail VARCHAR(100) UNIQUE,
  studenttype VARCHAR(45),
  studentactive TINYINT DEFAULT 1,

  PRIMARY KEY (studentid)
);

ALTER TABLE tblstudent 
ADD studentcourse VARCHAR(50) DEFAULT 'Unassigned';

UPDATE tblstudent 
SET studentcourse = 'Unassigned' 
WHERE studentcourse IS NULL;

ALTER TABLE tbluser DROP FOREIGN KEY staffid;
