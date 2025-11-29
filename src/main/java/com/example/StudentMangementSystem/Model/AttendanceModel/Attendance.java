package com.example.StudentMangementSystem.Model.AttendanceModel;

import java.util.Date;

public class Attendance {

        private Date date;
        private Status status;

        public Attendance() {
        }

        public Attendance(Date date, Status status) {
            this.date = date;
            this.status = status;
        }

        public Date getDate() {
            return date;
        }

        public void setDate(Date date) {
            this.date = date;
        }

        public Status getStatus() {
            return status;
        }

        public void setStatus(Status status) {
            this.status = status;
        }
    }


