package main

import (
    "log"
    "net/http"
    "github.com/rs/cors"
)

func main() {
    gateway := NewAPIGateway()
    gateway.SetupRoutes()
    
    // CORS configuration
    c := cors.New(cors.Options{
        AllowedOrigins:   []string{"*"},
        AllowedMethods:   []string{"GET", "POST", "PUT", "DELETE", "OPTIONS"},
        AllowedHeaders:   []string{"*"},
        AllowCredentials: true,
    })
    
    handler := c.Handler(gateway.Router)
    
    log.Println("API Gateway starting on :8000")
    log.Fatal(http.ListenAndServe(":8000", handler))
}