// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

namespace Greeting

/// A language that knows how to salute.
type Language =
    | German
    | English
    | Spanish
    | Portuguese

/// Functions over languages.
[<RequireQualifiedAccess>]
module Language =
    /// All supported languages.
    let all = [ German; English; Spanish; Portuguese ]

    /// The ISO 639-1 code of a language.
    let code language =
        match language with
        | German -> "de"
        | English -> "en"
        | Spanish -> "es"
        | Portuguese -> "pt"

    /// The salute of a language.
    let salute language =
        match language with
        | German -> "Hallo"
        | English -> "Hello"
        | Spanish -> "Hola"
        | Portuguese -> "Olá"

    /// Finds a language by its code.
    let parse (text: string) : Result<Language, string> =
        all
        |> List.tryFind (fun language -> code language = text.ToLowerInvariant())
        |> Option.map Ok
        |> Option.defaultValue (Error(sprintf "Unknown language: %s" text))
