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

import java.util.ArrayList;
import java.util.List;

public class Lexer {

	private final String source;
	private int pos = 0;
	private int line = 1; // still tracked for error reporting

	public Lexer(String source) {
		this.source = source;
	}

	public List<Token> tokenize() {
		List<Token> tokens = new ArrayList<>();

		while (pos < source.length()) {
			skipWhitespacesAndComments();
			if (pos >= source.length())
				break;

			char c = source.charAt(pos);

			if (c == '{') {
				tokens.add(new Token(TokenType.LBRACE, "{", line));
				pos++;
			} else if (c == '}') {
				tokens.add(new Token(TokenType.RBRACE, "}", line));
				pos++;
			} else if (Character.isLetter(c) || c == '_') {
				tokens.add(readIdentifier());
			} else {
				throw new LexerException("Unexpected character '" + c + "' at line " + line);
			}
		}

		tokens.add(new Token(TokenType.EOF, "", line));
		return tokens;
	}

	private void skipWhitespacesAndComments() {
		while (pos < source.length()) {
			char c = source.charAt(pos);

			// EOL treated as whitespace — not significant
			if (Character.isWhitespace(c)) {
				if (c == '\n')
					line++; // still increment for error reporting
				pos++;

				// skip single-line comments //...
			} else if (pos + 1 < source.length() && source.charAt(pos) == '/' && source.charAt(pos + 1) == '/') {
				while (pos < source.length() && source.charAt(pos) != '\n') {
					pos++;
				}

			} else {
				break;
			}
		}
	}

	private Token readIdentifier() {
		int start = pos;
		while (pos < source.length() && (Character.isLetterOrDigit(source.charAt(pos)) || source.charAt(pos) == '_')) {
			pos++;
		}
		return new Token(TokenType.IDENTIFIER, source.substring(start, pos), line);
	}
}