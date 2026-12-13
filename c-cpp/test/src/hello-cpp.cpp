// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

#include <cstdlib>
#include <iostream>
#include <stdexcept>

#include "greeter.hpp"

int
main(int argc, char *argv[])
{
    const Greeter greeter({
        { "de", "Hallo" },
        { "en", "Hello" },
        { "es", "Hola" },
        { "fr", "Bonjour" },
        { "it", "Ciao" },
        { "pt", "Olá" },
    });
    const std::string language = argc > 1 ? argv[1] : "en";
    const std::string name = argc > 2 ? argv[2] : "";
    try {
        std::cout << greeter.greet(language, name) << std::endl;
    } catch (const std::invalid_argument &error) {
        std::cerr << error.what() << std::endl;
        std::cerr << "Supported languages:";
        for (const auto &code : greeter.languages()) {
            std::cerr << ' ' << code;
        }
        std::cerr << std::endl;
        return EXIT_FAILURE;
    }
    return EXIT_SUCCESS;
}
