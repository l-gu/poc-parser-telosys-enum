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
package org.telosys.tools.model;

//Enumeration.java
import java.util.List;
import java.util.Collections;

public class Enumeration {
	
	private final String name;
	private final List<EnumerationValue> values;

	public Enumeration(String name, List<EnumerationValue> values) {
		this.name = name;
		this.values = Collections.unmodifiableList(values);
	}

	public String getName() {
		return name;
	}

	public List<EnumerationValue> getValues() {
		return values;
	}

	@Override
	public String toString() {
		return "Enumeration{ name='" + name + "', values=" + values + " }";
	}
}