# Spring Glossary

## Bean

An object created and managed by the Spring container.

## IoC

Inversion of Control: object creation and lifecycle control move from application call sites to a container/framework.

## Dependency injection

Supplying required collaborators through constructors or methods instead of constructing them internally.

## Transaction

A unit of database work that commits together on success or rolls back on failure.

## Persistence context

The JPA-managed set of entity instances tracked during a unit of work. Hibernate detects entity changes and writes SQL during flush/commit.

## DTO

An object representing data at a boundary. API DTOs keep HTTP contracts separate from persistence entities.

## Authentication

Establishing who the caller is.

## Authorization

Deciding what an authenticated caller may do.
