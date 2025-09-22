# Movie Database App

A mobile application themed around a *Movie Database*, using the TMDB API.

## Screens

The app includes five screens:
- **Trending**
- **Search**
- **Watchlist**
- **Detail**
- **Similar Movies**

## Data Handling

- **Trending movies** are fetched from the TMDB API via Retrofit and stored locally using Room.  
  If the data is not outdated (older than one day according to the API), it is loaded from Room instead of being fetched again.
- **Search**, **Similar Movies**, and **Detail** screens retrieve data directly from the API.
- **Watchlist** is fully local and does not require API access; it is implemented using Room.

## Architecture & Tech Stack

- The app follows the **MVVM architecture**.
- **Dependency Injection** is heavily used via **Hilt**.

## Notifications

When a user adds a movie to their watchlist, they receive a notification later asking if they want to watch it.  
For evaluation purposes, the delay is set to **10 seconds**, but in a real-world scenario, it would be something like a week.

Notification preferences (on/off) are handled using **DataStore**.

## Permissions

The app only requires:
- Internet access
- Notification permission

## Local Setup

To run the app locally, add the following line to your `local.properties` file:

```
TMDB_BEARER_TOKEN=andherethetoken
```

Use a bearer token obtained from the TMDB API:  
[TMDB API Getting Started Guide](https://developer.themoviedb.org/reference/intro/getting-started)

UI Showcase:

![img.png](app/docImages/img.png)



![img_1.png](app/docImages/img_1.png)


![img_2.png](app/docImages/img_2.png)