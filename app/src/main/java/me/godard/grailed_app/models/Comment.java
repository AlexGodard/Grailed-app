package me.godard.grailed_app.models;

import me.godard.grailed_app.models.User;

/**
 * Created by alexgodard on 8/23/15.
 */
public class Comment {
        private User author;
        private String message;
        private String elapsedTime;

        public Comment(int id, String username, String elapsedTime, String message){
            this.author = new User(id, username);
            this.message = message;
            this.elapsedTime = elapsedTime;
        }

        public User getAuthor() {
            return author;
        }

        public void setAuthor(User author) {
            this.author = author;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getElapsedTime() {
            return elapsedTime;
        }

        public void setElapsedTime(String elapsedTime) {
            this.elapsedTime = elapsedTime;
        }
}
