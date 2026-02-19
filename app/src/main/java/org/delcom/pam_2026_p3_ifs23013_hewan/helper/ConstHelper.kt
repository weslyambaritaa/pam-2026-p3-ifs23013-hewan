package org.delcom.pam_2026_p3_ifs23013_hewan.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Animals(path = "animals"),
        AnimalsDetail(path = "animals/{name}"),
    }
}