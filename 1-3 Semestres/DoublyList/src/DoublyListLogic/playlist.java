package DoublyListLogic;

import java.util.Scanner;

public class playlist {

	private class Node {
		String songName;
		Node next;
		Node prev;

		Node(String songName) {
			this.songName = songName;

		}
	}

	private Node head = null;
	private Node tail = null;

	public void addSong(String songName) {
		Node newNode = new Node(songName);

		if (head == null) {
			head = tail = newNode;
		} else {
			tail.next = newNode;
			newNode.prev = tail;
			tail = newNode;
		}

		System.out.println("song added: " + songName);
	}

	public void show() {
		if (head == null) {
			System.out.println("the playlist is empty.");
			return;

		}

		Node temp = head;

		System.out.println("Playlist: ");

		while (temp != null) {
			System.out.println(temp.songName);
			temp = temp.next;
		}

		System.out.println("END");

	}

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		playlist playlist = new playlist();

		int option = 0;

		while (option != 3) {
			System.out.println("\n---MENU---");
			System.out.println("1. add a song");
			System.out.println("2. show playlist");
			System.out.println("3. exit");
			System.out.println("choose an option");

			option = sc.nextInt();
			sc.nextLine();

			switch (option) {

			case 1:
				System.out.println("Enter the name of the song");
				String name = sc.nextLine();
				playlist.addSong(name);
				break;

			case 2:
				playlist.show();
				break;

			case 3:
				System.out.println("Exiting...");
				break;

			default:
				System.out.println("Invalid option.");
			}
		}

		sc.close();

	}
}