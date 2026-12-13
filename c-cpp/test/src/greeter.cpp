// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

#include "greeter.hpp"

#include <stdexcept>
#include <utility>

Greeter::Greeter(std::map<std::string, std::string> salutes)
    : salutes(std::move(salutes))
{
}

std::string
Greeter::greet(const std::string &language, const std::string &name) const
{
    const auto found = this->salutes.find(language);
    if (found == this->salutes.end()) {
        throw std::invalid_argument("Unknown language: " + language);
    }
    return found->second + ", " + (name.empty() ? "World" : name) + "!";
}

std::vector<std::string>
Greeter::languages() const
{
    std::vector<std::string> codes;
    codes.reserve(this->salutes.size());
    for (const auto &[code, salute] : this->salutes) {
        codes.push_back(code);
    }
    return codes;
}
