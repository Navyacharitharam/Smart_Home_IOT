cmake_minimum_required(VERSION 3.10)
project(SensorParser)

set(CMAKE_CXX_STANDARD 17)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

find_package(RapidJSON REQUIRED)

include_directories(include)
include_directories(${RAPIDJSON_INCLUDE_DIRS})

add_executable(sensor_parser 
    src/sensor_parser.cpp
    src/main.cpp
)

# Test executable
add_executable(test_parser
    src/sensor_parser.cpp
    test/test_parser.cpp
)

enable_testing()
add_test(NAME ParserTests COMMAND test_parser)