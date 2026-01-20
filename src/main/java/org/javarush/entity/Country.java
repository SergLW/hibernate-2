package org.javarush.entity;
@jakarta.persistence.Entity
@jakarta.persistence.Table(name = "country")
public class Country {
@jakarta.persistence.Id
@jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
@jakarta.persistence.Column(name = "country_id", columnDefinition = "smallint UNSIGNED not null")
private java.lang.Integer id;

public java.lang.Integer getId() {
  return id;
}public void setId(java.lang.Integer id) {
  this.id = id;
}

}