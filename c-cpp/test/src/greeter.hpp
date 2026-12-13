// SPDX-FileCopyrightText: Copyright (C) 2025-2026 Fabrício Barros Cabral
// SPDX-License-Identifier: MIT

#ifndef GREETER_HPP
#define GREETER_HPP

#include <map>
#include <string>
#include <vector>

class Greeter final {
public:
    explicit Greeter(std::map<std::string, std::string> salutes);
    std::string greet(const std::string &language,
        const std::string &name) const;
    std::vector<std::string> languages() const;

private:
    const std::map<std::string, std::string> salutes;
};

#endif
