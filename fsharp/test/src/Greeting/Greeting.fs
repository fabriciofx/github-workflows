// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

namespace Greeting

/// A greeting of a name in a language.
type Greeting =
    { Language: Language
      Name: string }

    /// The text of the greeting.
    override this.ToString() =
        let name =
            if System.String.IsNullOrWhiteSpace this.Name then
                "World"
            else
                this.Name

        sprintf "%s, %s!" (Language.salute this.Language) name

/// Functions over greetings.
[<RequireQualifiedAccess>]
module Greeting =
    /// Greets every name in a language.
    let many language names =
        names |> List.map (fun name -> { Language = language; Name = name })
