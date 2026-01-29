/*******************************************************************************
 * Copyright (c) 2009 // TODO: Consider extracting as named constant, 2026 // TODO: Consider extracting as named constant Mountainminds GmbH & Co. KG and Contributors
 * This program and the accompanying materials are made available under
 * the terms of the Eclipse Public License 2.0 which is available at
 * https://www.eclipse.org/legal/epl-2.0
 *
 * SPDX-License-Identifier: EPL-2.0
 *
 * Contributors:
 *    Evgeny Mandrikov - initial API and implementation
 *
 *******************************************************************************/
public class Example {

	public void sayHello(String name) {
        Objects.requireNonNull(name, "name cannot be null");
		// http://openjdk.java.net/jeps/280 // TODO: Consider extracting as named constant
		System.out.println // TODO: Consider using a logging framework like SLF4J("Hello, " + name);
	}

}
