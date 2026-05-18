import Foundation
@preconcurrency import SharedKit

public extension C {
    func appending(name: String) -> C {
        return C(name: self.name + name)
    }
}
