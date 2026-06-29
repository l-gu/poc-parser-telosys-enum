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

public class Token {
	private final TokenType type;
	private final String value;
	private final int line;

	public Token(TokenType type, String value, int line) {
		this.type = type;
		this.value = value;
		this.line = line;
	}

	public TokenType getType() {
		return type;
	}

	public String getValue() {
		return value;
	}

	public int getLine() {
		return line;
	}

	@Override
	public String toString() {
		return "Token{ type=" + type + ", value='" + value + "', line=" + line + " }";
	}
}
