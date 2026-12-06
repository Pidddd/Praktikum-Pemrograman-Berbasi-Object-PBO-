/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.polinema.repository;

import id.ac.polinema.model.User;

public interface UserRepository {

    User findByUsername(String username);
}
