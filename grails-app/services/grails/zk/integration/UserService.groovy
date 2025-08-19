package grails.zk.integration

import grails.gorm.transactions.Transactional

@Transactional
class UserService {

    def getAllUsers() {
        return User.list()
    }
    
    def saveUser(String name, String email) {
        User user = new User(name: name, email: email)
        return user.save(flush: true)
    }
    
    def deleteUser(Long id) {
        User user = User.get(id)
        if (user) {
            user.delete(flush: true)
            return true
        }
        return false
    }
}

