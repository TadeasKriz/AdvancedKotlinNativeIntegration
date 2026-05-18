import Foundation
import SharedKit
import NativeC

public func consume(c: C) {
    Consumer().consumeC(c: c.appending(name: "(change in NativeB)"))
}
