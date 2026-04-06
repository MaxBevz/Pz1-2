package com.example.myfirstapp.models;

import androidx.databinding.BaseObservable;
import androidx.databinding.Bindable;

import com.example.myfirstapp.BR;

public class User extends BaseObservable {

    private String firstName = "";
    private String lastName = "";
    private String age = "";
    private String passport = "";

    // First Name
    @Bindable
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
        notifyPropertyChanged(BR.firstName);
    }

    // Last Name
    @Bindable
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
        notifyPropertyChanged(BR.lastName);
    }

    // Age (String)
    @Bindable
    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
        notifyPropertyChanged(BR.age);
        notifyPropertyChanged(BR.ageInt); // 🔥 важливо для visibility
    }

    // Age як число (для логіки)
    @Bindable
    public int getAgeInt() {
        try {
            return Integer.parseInt(age);
        } catch (Exception e) {
            return 0;
        }
    }

    // Passport
    @Bindable
    public String getPassport() {
        return passport;
    }

    public void setPassport(String passport) {
        this.passport = passport;
        notifyPropertyChanged(BR.passport);
    }
}