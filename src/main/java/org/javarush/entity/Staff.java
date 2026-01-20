package org.javarush.entity;
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "staff")
public class Staff {
@jakarta.persistence.Id
@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
@jakarta.persistence.Column(name = "staff_id", columnDefinition = "tinyint UNSIGNED not null")
private java.lang.Short id;

public java.lang.Short getId() {
  return id;
}public void setId(java.lang.Short id) {
  this.id = id;
}

}