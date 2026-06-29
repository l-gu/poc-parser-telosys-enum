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

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.telosys.tools.model.Enumeration;

public class EnumFileLoader {

	private EnumFileLoader() {}
	
	public static Enumeration load(String filePath) throws IOException {
		String source = new String(Files.readAllBytes(Paths.get(filePath)));
		Lexer lexer   = new Lexer(source);
		Parser parser = new Parser(lexer.tokenize());
		return parser.parse();
	}
}
