package grails.zk.integration

class User {
    String name
    String email
    Date dateCreated
    Date lastUpdated

    static constraints = {
        name blank: false, maxSize: 100
        email email: true, unique: true
    }
    
    String toString() {
        return name
    }
}

