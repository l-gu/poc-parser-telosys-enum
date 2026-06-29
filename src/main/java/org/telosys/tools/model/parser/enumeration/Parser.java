/**
 *  Copyright (C) 2008-2017  Telosys project org. ( http://www.telosys.org/ )
 *
 *  Licensed under the GNU LESSER GENERAL PUBLIC LICENSE, Version 3.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *          http://www.gnu.org/licenses/lgpl.html
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package org.telosys.tools.model.parser.enumeration;

//Parser.java
import java.util.ArrayList;
import java.util.List;

import org.telosys.tools.model.Enumeration;
import org.telosys.tools.model.EnumerationValue;

public class Parser {

	private final List<Token> tokens;
	private int pos = 0;

	public Parser(List<Token> tokens) {
		this.tokens = tokens;
	}

	// Parse exactly ONE enumeration per file
	public Enumeration parse() {
		Enumeration enumeration = parseEnumeration();

		// Ensure nothing remains after the single enumeration
		if (current().getType() != TokenType.EOF) {
			throw new ParserException("Unexpected token '" + current().getValue() + "' at line " + current().getLine()
					+ " — only one enumeration is allowed per .enum file");
		}
		return enumeration;
	}

	private Enumeration parseEnumeration() {
		Token nameToken = expect(TokenType.IDENTIFIER);
		String name = nameToken.getValue();

		expect(TokenType.LBRACE);

		List<EnumerationValue> values = new ArrayList<>();
		while (current().getType() != TokenType.RBRACE) {
			if (current().getType() == TokenType.EOF) {
				throw new ParserException("Unexpected end of file — missing '}' for enumeration '" + name + "'");
			}
			Token valueToken = expect(TokenType.IDENTIFIER);
			values.add(new EnumerationValue(valueToken.getValue()));
		}

		expect(TokenType.RBRACE);

		return new Enumeration(name, values);
	}

	private Token current() {
		return tokens.get(pos);
	}

	private Token expect(TokenType expected) {
		Token token = current();
		if (token.getType() != expected) {
			throw new ParserException("Expected " + expected + " but got " + token.getType() + " ('" + token.getValue()
					+ "')" + " at line " + token.getLine());
		}
		pos++;
		return token;
	}
}
