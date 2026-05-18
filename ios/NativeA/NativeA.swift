import Foundation
import SharedKit
import NativeC

public func produceC() -> C {
    return Producer().produceC().appending(name: "(change in NativeA)")
}
