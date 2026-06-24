package com.example.demo.service.impl;

import com.example.demo.dto.RequestDTO;
import com.example.demo.dto.ResponseDTO;
import com.example.demo.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    @Override
    public ResponseDTO process(RequestDTO request) {

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();

        long sum = 0;

        StringBuilder allAlphabets = new StringBuilder();

        for (String item : request.getData()) {

            if (item.matches("\\d+")) {

                long number = Long.parseLong(item);

                sum += number;

                if (number % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }

            } else if (item.matches("[a-zA-Z]+")) {

                alphabets.add(item.toUpperCase());

                allAlphabets.append(item);

            } else {

                specialCharacters.add(item);
            }
        }

        ResponseDTO response = new ResponseDTO();

        response.setSuccess(true);

        // CHANGE THESE 3 VALUES
        response.setUser_id("vaidehi_singh_11062005");
        response.setEmail("vaidehisingh76290@gmail.com");
        response.setRoll_number("2310991234");

        response.setOdd_numbers(oddNumbers);
        response.setEven_numbers(evenNumbers);
        response.setAlphabets(alphabets);
        response.setSpecial_characters(specialCharacters);

        response.setSum(String.valueOf(sum));

        response.setConcat_string(
                generateAlternatingCapsReverse(
                        allAlphabets.toString()
                )
        );

        return response;
    }

    private String generateAlternatingCapsReverse(String input) {

        String reversed =
                new StringBuilder(input)
                        .reverse()
                        .toString();

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < reversed.length(); i++) {

            if (i % 2 == 0) {
                result.append(
                        Character.toUpperCase(
                                reversed.charAt(i)
                        )
                );
            } else {
                result.append(
                        Character.toLowerCase(
                                reversed.charAt(i)
                        )
                );
            }
        }

        return result.toString();
    }
}