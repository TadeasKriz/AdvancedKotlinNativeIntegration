import SwiftUI
import SharedKit
import NativeA
import NativeB
import NativeC

struct ContentView: View {
    var body: some View {
        VStack {
            Button("Click me!") {
                consume(c: produceC().appending(name: "(change in App)"))
            }
        }
        .frame(maxWidth: .infinity, maxHeight: .infinity, alignment: .top)
        .padding()
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
