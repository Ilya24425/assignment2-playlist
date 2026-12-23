# Assignment 2: Playlist

This program is the core of a music app with artists, songs and playlists. An artist never changes, and each song belongs to one artist. A song counts its plays and likes. A playlist keeps songs in order, and one song can be in several playlists.

![Class diagram](docs/classes.png)

## How to compile and run

    javac -d out src/*.java
    java -cp out Main
    java -cp out LabTests

![Main output](docs/screenshots/main.png)
![Tests](docs/screenshots/tests.png)

## Questions

getArtist() can return the original object because Artist is immutable and cannot be changed. getSongs() must return a new array to protect the playlist from external modifications.

The relationship between Playlist and Song is aggregation because a song can exist without a playlist and can belong to several playlists.

One bug I encountered was that removing a song left an empty space in the array. I fixed it by shifting all following songs one position to the left and setting the last element to null.

## AI use

Tool: Claude. Used to help me understand what i need to write and some others advices.
