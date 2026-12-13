// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

open Greeting

[<EntryPoint>]
let main argv =
    let code, names =
        match List.ofArray argv with
        | [] -> "en", [ "World" ]
        | [ code ] -> code, [ "World" ]
        | code :: names -> code, names

    match Language.parse code with
    | Ok language ->
        Greeting.many language names |> List.iter (string >> printfn "%s")
        0
    | Error message ->
        eprintfn "%s" message
        1
