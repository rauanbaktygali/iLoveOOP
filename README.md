# Assignment 2. Playlist

## 1. What the program does
This program is the core of a music app. An artist has a name, a genre and a debut year. A song belongs to one artist and counts its plays and likes. A playlist keeps songs in a fixed order, and one song can be in several playlists.

![Class diagram](docs/classes.png)

## 2. How to compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

![Main output](docs/screenshots/main.png)

![Tests](docs/screenshots/tests.png)

## 3. getArtist() and getSongs()
getArtist() can return the object itself because Artist cannot be changed: all fields are final and there are no setters. getSongs() must return a new array because an array can be changed. With the original array, other code could remove or replace songs without using the Playlist methods.

## 4. Aggregation and one bug
Playlist and Song is an aggregation because a song is created outside the playlist and still exists after it is removed from it.

Bug: likeRate() returned 0.0 for 1 like and 2 plays. I wrote (double) (likes / plays), so two int values were divided first. I fixed it with (double) likes / plays.

## 5. AI use
AI helped me with formating the int seconds to string in "mm:ss" format in Song.java and to fix some misprints.
