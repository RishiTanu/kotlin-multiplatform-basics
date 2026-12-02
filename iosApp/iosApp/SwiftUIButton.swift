//
//  SwiftUIButton.swift
//  iosApp
//
//  Created by Sotbella on 03/08/26.
//  Copyright © 2026 orgName. All rights reserved.
//

import SwiftUI
import composeApp



struct SwiftUIButton: View {
    var label : String
    var action: () -> Void
    
    var body: some View {
        Button(action: action){
            Text(label).font(.headline)
        }
    }
}

#Preview {
    SimpleIosButton(action:{}, label: "Hello")
}
