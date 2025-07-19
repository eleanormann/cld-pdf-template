# clj-pdf-template

A helper for creating a trifold duplex leaflet in pdf. It is not a generic app; it is created for a specific document layout. 

## Usage

repl
start a repl and run `(make-pdf map-of-confidential-info)` to create a file in the root directory and labelled "MMMM-YYYY-DRAFT.pdf"  (e.g. August-2025-DRAFT.pdf). 

or 

command line
create the confidential info map in an edn file, then in the root directory, run the main via lein, specifying the location of the edn and chosing a filename and location for the pdf output, so that it isn't stored in the project and accidentally committed to the repo, e.g. `lein run "/Users/username/my-confidential-content.edn" "/Users/username/output.pdf"` 

params


## License

Copyright © 2025 FIXME

This program and the accompanying materials are made available under the
terms of the Eclipse Public License 2.0 which is available at
http://www.eclipse.org/legal/epl-2.0.

This Source Code may also be made available under the following Secondary
Licenses when the conditions for such availability set forth in the Eclipse
Public License, v. 2.0 are satisfied: GNU General Public License as published by
the Free Software Foundation, either version 2 of the License, or (at your
option) any later version, with the GNU Classpath Exception which is available
at https://www.gnu.org/software/classpath/license.html.
